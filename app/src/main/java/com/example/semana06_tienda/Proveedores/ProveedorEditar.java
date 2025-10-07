package com.example.semana06_tienda.Proveedores;

import static com.example.semana06_tienda.Servidor.servidorurl;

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

import com.example.semana06_tienda.R;
import com.loopj.android.http.AsyncHttpClient;
import com.loopj.android.http.AsyncHttpResponseHandler;
import com.loopj.android.http.RequestParams;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import cz.msebera.android.httpclient.Header;

public class ProveedorEditar extends AppCompatActivity implements View.OnClickListener {

    EditText txtNom,txtRuc,txtCel,txtCor,txtDir;
    Button btnAcProv;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_proveedor_editar);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        txtNom = findViewById(R.id.edtActNomP);
        txtRuc = findViewById(R.id.edtActRucP);
        txtCel = findViewById(R.id.edtActCelP);
        txtCor = findViewById(R.id.edtActCor);
        txtDir = findViewById(R.id.edtActDir);

        btnAcProv = findViewById(R.id.btnActProv);
        btnAcProv.setOnClickListener(this);
        String id_proveedor = getIntent().getStringExtra("id_proveedor");
        Toast.makeText(this, "El ID de contacto recibido es: " + id_proveedor, Toast.LENGTH_SHORT).show();

        ConsultarProveedor(id_proveedor);
    }

    private void ConsultarProveedor(String idProveedor) {
        String url = servidorurl + "consultar_proveedor.php";

        RequestParams params = new RequestParams();
        params.put("id", idProveedor);

        AsyncHttpClient httpClient = new AsyncHttpClient();
        httpClient.post(url, new AsyncHttpResponseHandler() {
            @Override
            public void onSuccess(int statusCode, Header[] headers, byte[] responseBody) {
                try {
                    String respuesta = new String(responseBody);
                    JSONArray array = new JSONArray(respuesta);
                    int idBuscado = Integer.parseInt(idProveedor);


                    for (int i = 0; i < array.length(); i++) {

                        JSONObject obj = array.getJSONObject(i);
                        int id = obj.getInt("id_proveedor");

                        if(id == idBuscado) {
                            txtNom.setText(obj.getString("nom_proveedor"));
                            txtRuc.setText(obj.getString("ruc_proveedor"));
                            txtCel.setText(obj.getString("cel_proveedor"));
                            txtCor.setText(obj.getString("email_proveedor"));
                            txtDir.setText(obj.getString("dir_proveedor"));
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

        if(v==btnAcProv)
        {
            ActualizarProveedor();
        }
    }

    private void ActualizarProveedor() {
        String nom= txtNom.getText().toString().trim();
        String ruc= txtRuc.getText().toString().trim();
        String cel= txtCel.getText().toString().trim();
        String cor= txtCor.getText().toString().trim();
        String dir= txtDir.getText().toString().trim();

        if (nom.isEmpty() || ruc.isEmpty()|| cel.isEmpty()|| cor.isEmpty()|| dir.isEmpty()) {
            Toast.makeText(this, "Por favor completa todos los campos", Toast.LENGTH_SHORT).show();
            return;
        }

        String id_proveedor = getIntent().getStringExtra("id_proveedor");
        String url = servidorurl + "actualizar_proveedor.php";

        // Crear parámetros para enviar
        RequestParams params = new RequestParams();
        params.put("id", id_proveedor);
        params.put("nom", nom);
        params.put("ruc", ruc);
        params.put("cel", cel);
        params.put("cor", cor);
        params.put("dir", dir);

        AsyncHttpClient client = new AsyncHttpClient();
        client.post(url, params, new AsyncHttpResponseHandler() {
            @Override
            public void onSuccess(int statusCode, Header[] headers, byte[] responseBody) {
                String respuesta = new String(responseBody);
                if (respuesta.contains("success")) {
                    Toast.makeText(getApplicationContext(), "Proveedor actualizado correctamente", Toast.LENGTH_SHORT).show();
                    finish();
                } else {
                    Toast.makeText(getApplicationContext(), "Error al actualizar el Proveedor", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(int statusCode, Header[] headers, byte[] responseBody, Throwable error) {
                Toast.makeText(getApplicationContext(), "Error de conexión con el servidor", Toast.LENGTH_SHORT).show();
            }
        });
    }
}