package com.example.semana06_tienda.Clientes;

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

public class ClienteEditar extends AppCompatActivity implements View.OnClickListener{

    EditText txtNom,txtAp, txtAm, txtDni, txtCor, txtCel, txtDir, txtUser,txtPass;
    Button btnAcCli;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_cliente_editar);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        txtNom = findViewById(R.id.edtActNomCli);
        txtAp = findViewById(R.id.edtActApCli);
        txtAm = findViewById(R.id.edtActAmatCli);
        txtDni = findViewById(R.id.edtActDocuCli);
        txtCor = findViewById(R.id.edtActCorCli);
        txtCel = findViewById(R.id.edtActCelCli);
        txtDir = findViewById(R.id.edtActDirCli);
        txtUser = findViewById(R.id.edtActUserCli);
        txtPass = findViewById(R.id.edtActPassCli);

        btnAcCli = findViewById(R.id.btnActCli);
        btnAcCli.setOnClickListener(this);

        String id_cliente = getIntent().getStringExtra("id_cliente");
        Toast.makeText(this, "El ID de contacto recibido es: " + id_cliente, Toast.LENGTH_SHORT).show();

        ConsultarCliente(id_cliente);
    }

    private void ConsultarCliente(String idCliente) {
        String url = servidorurl + "consultar_cliente.php";

        RequestParams params = new RequestParams();
        params.put("id", idCliente);

        AsyncHttpClient httpClient = new AsyncHttpClient();
        httpClient.post(url, new AsyncHttpResponseHandler() {
            @Override
            public void onSuccess(int statusCode, Header[] headers, byte[] responseBody) {
                try {
                    String respuesta = new String(responseBody);
                    JSONArray array = new JSONArray(respuesta);
                    int idBuscado = Integer.parseInt(idCliente);


                    for (int i = 0; i < array.length(); i++) {

                        JSONObject obj = array.getJSONObject(i);
                        int id = obj.getInt("id_cliente");

                        if(id == idBuscado) {
                            txtNom.setText(obj.getString("nom_cliente"));
                            txtAp.setText(obj.getString("ap_cliente"));
                            txtAm.setText(obj.getString("am_cliente"));
                            txtDni.setText(obj.getString("ndoc_cliente"));
                            txtCor.setText(obj.getString("email_cliente"));
                            txtCel.setText(obj.getString("cel_cliente"));
                            txtDir.setText(obj.getString("dir_cliente"));
                            txtUser.setText(obj.getString("user_cliente"));
                            txtPass.setText(obj.getString("pass_cliente"));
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
        if(v==btnAcCli)
        {
            ActualizarCliente();
        }
    }

    private void ActualizarCliente() {
        String nom= txtNom.getText().toString().trim();
        String ap= txtAp.getText().toString().trim();
        String am= txtAm.getText().toString().trim();
        String dni= txtDni.getText().toString().trim();
        String cor= txtCor.getText().toString().trim();
        String cel= txtCel.getText().toString().trim();
        String dir= txtDir.getText().toString().trim();
        String user= txtUser.getText().toString().trim();
        String pass= txtPass.getText().toString().trim();

        if (nom.isEmpty() || ap.isEmpty()|| am.isEmpty()|| dni.isEmpty()|| cor.isEmpty()|| cel.isEmpty()|| dir.isEmpty()|| user.isEmpty()|| pass.isEmpty()) {
            Toast.makeText(this, "Por favor completa todos los campos", Toast.LENGTH_SHORT).show();
            return;
        }

        String id_cliente = getIntent().getStringExtra("id_cliente");
        String url = servidorurl + "actualizar_cliente.php";

        // Crear parámetros para enviar
        RequestParams params = new RequestParams();
        params.put("id", id_cliente);
        params.put("nom", nom);
        params.put("ap", ap);
        params.put("am", am);
        params.put("dni", dni);
        params.put("cor", cor);
        params.put("cel", cel);
        params.put("dir", dir);
        params.put("user", user);
        params.put("pass", pass);

        AsyncHttpClient client = new AsyncHttpClient();
        client.post(url, params, new AsyncHttpResponseHandler() {
            @Override
            public void onSuccess(int statusCode, Header[] headers, byte[] responseBody) {
                String respuesta = new String(responseBody);
                if (respuesta.contains("success")) {
                    Toast.makeText(getApplicationContext(), "Cliente actualizado correctamente", Toast.LENGTH_SHORT).show();
                    finish();
                } else {
                    Toast.makeText(getApplicationContext(), "Error al actualizar el Cliente", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(int i, Header[] headers, byte[] bytes, Throwable throwable) {
                Toast.makeText(getApplicationContext(), "Error de conexión con el servidor", Toast.LENGTH_SHORT).show();
            }
        });
    }
}