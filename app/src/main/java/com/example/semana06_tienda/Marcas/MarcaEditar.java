package com.example.semana06_tienda.Marcas;

import static com.example.semana06_tienda.Servidor.servidorurl;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.semana06_tienda.MainActivity;
import com.example.semana06_tienda.R;
import com.loopj.android.http.AsyncHttpClient;
import com.loopj.android.http.AsyncHttpResponseHandler;
import com.loopj.android.http.RequestParams;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import cz.msebera.android.httpclient.Header;

public class MarcaEditar extends AppCompatActivity implements View.OnClickListener {

    EditText edtNom,edtCol;
    Button btnAcM;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_marca_editar);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.btnAct), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        edtNom = findViewById(R.id.txtNom);
        edtCol = findViewById(R.id.txtCol);
        btnAcM = findViewById(R.id.btnActM);

        btnAcM.setOnClickListener(this);
        // Obtener el parámetro enviado
        String id_marca = getIntent().getStringExtra("id_marca");
        Toast.makeText(this, "El ID de contacto recibido es: " + id_marca, Toast.LENGTH_SHORT).show();

        ConsultarMarca(id_marca);
    }

    private void ConsultarMarca(String idMarca) {
        String url = servidorurl + "consultar_marca.php";

        RequestParams params = new RequestParams();
        params.put("id", idMarca);

        AsyncHttpClient httpClient = new AsyncHttpClient();
        httpClient.post(url, new AsyncHttpResponseHandler() {
            @Override
            public void onSuccess(int statusCode, Header[] headers, byte[] responseBody) {

                try {
                    String respuesta = new String(responseBody);
                    JSONArray array = new JSONArray(respuesta);
                    int idBuscado = Integer.parseInt(idMarca);


                    for (int i = 0; i < array.length(); i++) {

                        JSONObject obj = array.getJSONObject(i);
                        int id = obj.getInt("id_marca");

                        if(id == idBuscado) {
                            edtNom.setText(obj.getString("nom_marca"));
                            edtCol.setText(obj.getString("marcacol"));
                            break;
                        }
                    }


                } catch (JSONException e) {
                    Toast.makeText(getApplicationContext(), "Error al procesar datos", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(int i, Header[] headers, byte[] bytes, Throwable throwable) {
                Toast.makeText(getApplicationContext(), "Error al consultar contacto", Toast.LENGTH_SHORT).show();
            }
        });
    }

    @Override
    public void onClick(View v) {
        if(v== btnAcM)
        {
            ActualizarMarca();
        }
    }

    private void ActualizarMarca() {

        String nom= edtNom.getText().toString().trim();
        String col= edtCol.getText().toString().trim();
        if (nom.isEmpty() || col.isEmpty()) {
            Toast.makeText(this, "Por favor completa todos los campos", Toast.LENGTH_SHORT).show();
            return;
        }

        String id_marca = getIntent().getStringExtra("id_marca");
        String url = servidorurl + "actualizar_marca.php";

        // Crear parámetros para enviar
        RequestParams params = new RequestParams();
        params.put("id", id_marca);
        params.put("nom", nom);
        params.put("col", col);

        AsyncHttpClient client = new AsyncHttpClient();
        client.post(url, params, new AsyncHttpResponseHandler() {
            @Override
            public void onSuccess(int statusCode, Header[] headers, byte[] responseBody) {
                String respuesta = new String(responseBody);
                if (respuesta.contains("success")) {
                    Toast.makeText(getApplicationContext(), "Contacto actualizado correctamente", Toast.LENGTH_SHORT).show();
                    Intent next = new Intent(MarcaEditar.this, Marca_Lista.class);
                    startActivity(next);
                    //finish();
                } else {
                    Toast.makeText(getApplicationContext(), "Error al actualizar el contacto", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(int statusCode, Header[] headers, byte[] responseBody, Throwable error) {
                Toast.makeText(getApplicationContext(), "Error de conexión con el servidor", Toast.LENGTH_SHORT).show();
            }
        });
    }
}