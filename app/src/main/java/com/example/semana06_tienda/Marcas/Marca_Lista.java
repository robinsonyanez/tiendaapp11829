package com.example.semana06_tienda.Marcas;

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

public class Marca_Lista extends AppCompatActivity implements View.OnClickListener, AdapterView.OnItemClickListener {

    Button btnRgt;
    ListView lstMar;
    ArrayList<Marca> listMarca;
    Marca_Adapter adapter;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_marca_lista2);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.btnAct), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        btnRgt = findViewById(R.id.btnRegMarca);
        lstMar = findViewById(R.id.lstMarca);

        btnRgt.setOnClickListener(this);
        lstMar.setOnItemClickListener(this);

        listMarca = new ArrayList<>();
        adapter = new Marca_Adapter(this, listMarca);
        lstMar.setAdapter(adapter);

        ConsultarMarca();

    }

    private void ConsultarMarca() {
        String url = servidorurl + "consultar_marca.php";
        AsyncHttpClient httpClient = new AsyncHttpClient();
        httpClient.post(url, new AsyncHttpResponseHandler() {

            @Override
            public void onSuccess(int i, Header[] headers, byte[] bytes) {

                try {
                    String respuesta = new String(bytes);
                    JSONArray jsonArray = new JSONArray(respuesta);

                    listMarca.clear();

                    for (int x = 0; x < jsonArray.length(); x++)
                    {
                        JSONObject obj = jsonArray.getJSONObject(x);
                        int idMarca = obj.getInt("id_marca");
                        String nomMarca = obj.getString("nom_marca");
                        String colMarca = obj.getString("marcacol");

                        listMarca.add(new Marca(
                                idMarca,
                                nomMarca,
                                colMarca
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
        if(v == btnRgt)
        {
            Intent intent = new Intent(this,MarcaCrear.class);
            startActivity(intent);
        }
    }

    @Override
    public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
        TextView textView = view.findViewById(R.id.tvIdMarca);
        String valorId = textView.getText().toString();

        // Ahora abre el menú o diálogo con el valor obtenido
        mostrarMenuOpciones(view,valorId);
    }

    private void mostrarMenuOpciones(View anchorView, String valorId) {
        PopupMenu popupMenu = new PopupMenu(this, anchorView);
        popupMenu.getMenuInflater().inflate(R.menu.menu_marca, popupMenu.getMenu());

        popupMenu.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() {
            @Override
            public boolean onMenuItemClick(MenuItem item) {
                if(item.getItemId() == R.id.menuEditar)
                {
                    Intent intent = new Intent(getApplicationContext(), MarcaEditar.class);
                   intent.putExtra("id_marca", valorId);  // Enviar el parámetro "id"
                    startActivity(intent);
                    return true;
                }
                else if(item.getItemId() == R.id.menuEliminar)
                {
                    EliminarMarca(valorId);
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

    private void EliminarMarca(String valorId)
    {
        String url = servidorurl + "eliminar_marca.php";
        RequestParams params = new RequestParams();
        params.put("id", valorId);

        AsyncHttpClient client = new AsyncHttpClient();
        client.post(url, params, new AsyncHttpResponseHandler() {
            @Override
            public void onSuccess(int statusCode, Header[] headers, byte[] responseBody) {
                Toast.makeText(getApplicationContext(), "Contacto eliminado correctamente", Toast.LENGTH_SHORT).show();

                // 🔄 Volver a consultar para refrescar la lista
                ConsultarMarca();
            }

            @Override
            public void onFailure(int statusCode, Header[] headers, byte[] responseBody, Throwable error) {
                Toast.makeText(getApplicationContext(), "Error al eliminar contacto", Toast.LENGTH_SHORT).show();
            }
        });
    }
}