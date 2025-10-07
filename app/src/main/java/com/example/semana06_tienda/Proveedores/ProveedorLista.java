package com.example.semana06_tienda.Proveedores;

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

import com.example.semana06_tienda.R;
import com.loopj.android.http.AsyncHttpClient;
import com.loopj.android.http.AsyncHttpResponseHandler;
import com.loopj.android.http.RequestParams;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;

import cz.msebera.android.httpclient.Header;

public class ProveedorLista extends AppCompatActivity implements View.OnClickListener,AdapterView.OnItemClickListener{
    Button btnRgProv;
    ListView lstPro;
    ArrayList<Proveedor> listProv;
    ProveedorAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_proveedor_lista);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        btnRgProv = findViewById(R.id.btnRegProv);
        lstPro = findViewById(R.id.lstProv);

       btnRgProv.setOnClickListener(this);
        lstPro.setOnItemClickListener(this);

        listProv = new ArrayList<>();
        adapter = new ProveedorAdapter(this, listProv);
        lstPro.setAdapter(adapter);

        ConsultarProveedor();
    }
    private void ConsultarProveedor() {
        String url = servidorurl + "consultar_proveedor.php";
        AsyncHttpClient httpClient = new AsyncHttpClient();
        httpClient.post(url, new AsyncHttpResponseHandler() {
            @Override
            public void onSuccess(int i, Header[] headers, byte[] bytes) {
                try {
                    String respuesta = new String(bytes);
                    JSONArray jsonArray = new JSONArray(respuesta);

                    listProv.clear();

                    for (int x = 0; x < jsonArray.length(); x++)
                    {
                        JSONObject obj = jsonArray.getJSONObject(x);
                        int idProv = obj.getInt("id_proveedor");
                        String nomProv= obj.getString("nom_proveedor");
                        String rucProv = obj.getString("ruc_proveedor");
                        String celProv = obj.getString("cel_proveedor");
                        String emailProv = obj.getString("email_proveedor");
                        String direProv = obj.getString("dir_proveedor");

                        listProv.add(new Proveedor(
                                idProv,
                                nomProv,
                                rucProv,
                                celProv,
                                emailProv,
                                direProv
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
        if(v == btnRgProv)
        {
            Intent intent = new Intent(this, ProveedorCrear.class);
            startActivity(intent);
        }
    }
    @Override
    public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
        TextView textView = view.findViewById(R.id.tvIdProv);
        String valorId = textView.getText().toString();

        // Ahora abre el menú o diálogo con el valor obtenido
        mostrarMenuOpciones(view,valorId);
    }
    private void mostrarMenuOpciones(View view, String valorId) {
        PopupMenu popupMenu = new PopupMenu(this, view);
        popupMenu.getMenuInflater().inflate(R.menu.menu_proveedor, popupMenu.getMenu());

        popupMenu.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() {
            @Override
            public boolean onMenuItemClick(MenuItem item) {
                if(item.getItemId() == R.id.menuEditarP)
                {
                    Intent intent = new Intent(getApplicationContext(), ProveedorEditar.class);
                    intent.putExtra("id_proveedor", valorId);  // Enviar el parámetro "id"
                    startActivity(intent);
                    return true;
                }
                else if(item.getItemId() == R.id.menuEliminarP)
                {
                    EliminarProveedor(valorId);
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
    private void EliminarProveedor(String valorId)
    {
        String url = servidorurl + "eliminar_proveedor.php";
        RequestParams params = new RequestParams();
        params.put("id", valorId);

        AsyncHttpClient client = new AsyncHttpClient();
        client.post(url, params, new AsyncHttpResponseHandler() {
            @Override
            public void onSuccess(int statusCode, Header[] headers, byte[] responseBody) {
                Toast.makeText(getApplicationContext(), "Contacto eliminado correctamente", Toast.LENGTH_SHORT).show();

                // 🔄 Volver a consultar para refrescar la lista
                ConsultarProveedor();
            }

            @Override
            public void onFailure(int statusCode, Header[] headers, byte[] responseBody, Throwable error) {
                Toast.makeText(getApplicationContext(), "Error al eliminar contacto", Toast.LENGTH_SHORT).show();
            }
        });
    }





}