package com.example.semana06_tienda.Clientes;

import static com.example.semana06_tienda.Servidor.servidorurl;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ListView;
import android.widget.PopupMenu;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.semana06_tienda.Proveedores.Proveedor;
import com.example.semana06_tienda.Proveedores.ProveedorAdapter;
import com.example.semana06_tienda.Proveedores.ProveedorCrear;
import com.example.semana06_tienda.Proveedores.ProveedorEditar;
import com.example.semana06_tienda.R;
import com.loopj.android.http.AsyncHttpClient;
import com.loopj.android.http.AsyncHttpResponseHandler;
import com.loopj.android.http.RequestParams;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;

import cz.msebera.android.httpclient.Header;

public class ClienteLista extends AppCompatActivity implements View.OnClickListener, AdapterView.OnItemClickListener{

    Button btnRgCli;
    ListView lstCli;
    ArrayList<Cliente> listCli;
    ClienteAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_cliente_lista);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        btnRgCli = findViewById(R.id.btnRegistrarCli);
        lstCli = findViewById(R.id.lstCliente);
        btnRgCli.setOnClickListener(this);
        lstCli.setOnItemClickListener(this);

        listCli = new ArrayList<>();
        adapter = new ClienteAdapter(this, listCli);
        lstCli.setAdapter(adapter);

        ConsultarCliente();

    }

    private void ConsultarCliente() {
        String url = servidorurl + "consultar_cliente.php";
        AsyncHttpClient httpClient = new AsyncHttpClient();
        httpClient.post(url, new AsyncHttpResponseHandler() {
            @Override
            public void onSuccess(int i, Header[] headers, byte[] bytes) {
                try {
                    String respuesta = new String(bytes);
                    JSONArray jsonArray = new JSONArray(respuesta);

                    listCli.clear();

                    for (int x = 0; x < jsonArray.length(); x++)
                    {
                        JSONObject obj = jsonArray.getJSONObject(x);
                        int idCli = obj.getInt("id_cliente");
                        String nomCli= obj.getString("nom_cliente");
                        String apCli = obj.getString("ap_cliente");
                        String amCli = obj.getString("am_cliente");
                        String docuCli = obj.getString("ndoc_cliente");
                        String corCli = obj.getString("email_cliente");
                        String celCli = obj.getString("cel_cliente");
                        String direCli = obj.getString("dir_cliente");
                        String userCli = obj.getString("user_cliente");
                        String passCli = obj.getString("pass_cliente");


                        listCli.add(new Cliente(
                                idCli,
                                nomCli,
                                apCli,
                                amCli,
                                docuCli,
                                corCli,
                                celCli,
                                direCli,
                                userCli,
                                passCli
                        ));

                    }
                    adapter.notifyDataSetChanged();

                } catch (JSONException e) {
                    Toast.makeText(getApplicationContext(), "Error en JSON", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(int i, Header[] headers, byte[] bytes, Throwable throwable) {
            }
        });
    }

    @Override
    public void onClick(View v) {
        if(v == btnRgCli)
        {
            Intent intent = new Intent(this, ClienteCrear.class);
            startActivity(intent);
        }
    }

    @Override
    public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
        TextView textView = view.findViewById(R.id.tvItemId);
        String valorId = textView.getText().toString();

        // Ahora abre el menú o diálogo con el valor obtenido
        mostrarMenuOpciones(view,valorId);
    }

    private void mostrarMenuOpciones(View view, String valorId) {
        PopupMenu popupMenu = new PopupMenu(this, view);
        popupMenu.getMenuInflater().inflate(R.menu.menu_cliente, popupMenu.getMenu());

        popupMenu.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() {
            @Override
            public boolean onMenuItemClick(MenuItem item) {
                if(item.getItemId() == R.id.menuEditarC)
                {
                    Intent intent = new Intent(getApplicationContext(), ClienteEditar.class);
                    intent.putExtra("id_cliente", valorId);  // Enviar el parámetro "id"
                    startActivity(intent);
                    return true;
                }
                else if(item.getItemId() == R.id.menuEliminarC)
                {
                    EliminarCliente(valorId);
                    return true;
                }
                else
                {
                    return false;
                }
            }
        });

        popupMenu.show();
    }
    private void EliminarCliente(String valorId)
    {
        String url = servidorurl + "eliminar_cliente.php";
        RequestParams params = new RequestParams();
        params.put("id", valorId);

        AsyncHttpClient client = new AsyncHttpClient();
        client.post(url, params, new AsyncHttpResponseHandler() {
            @Override
            public void onSuccess(int statusCode, Header[] headers, byte[] responseBody) {
                Toast.makeText(getApplicationContext(), "Cliente eliminado correctamente", Toast.LENGTH_SHORT).show();

                // 🔄 Volver a consultar para refrescar la lista
                ConsultarCliente();
            }

            @Override
            public void onFailure(int statusCode, Header[] headers, byte[] responseBody, Throwable error) {
                Toast.makeText(getApplicationContext(), "Error al eliminar cliente", Toast.LENGTH_SHORT).show();
            }
        });
    }
}