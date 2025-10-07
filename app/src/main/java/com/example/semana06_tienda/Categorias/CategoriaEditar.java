package com.example.semana06_tienda.Categorias;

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

import org.json.JSONException;
import org.json.JSONObject;

public class CategoriaEditar extends AppCompatActivity implements View.OnClickListener {

    EditText categoria,id;
    Button btnCon, btnAct;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_categoria_editar);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.btnAct), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        categoria = findViewById(R.id.edtNombreCat);
        id = findViewById(R.id.edtID);
        btnAct = findViewById(R.id.btnActualizar);
        btnCon = findViewById(R.id.btnConsultar);

        btnAct.setOnClickListener(this);
        btnCon.setOnClickListener(this);


    }

    @Override
    public void onClick(View v) {
        if(v == btnCon)
        {
            ConsultarCategoria();

        }
        else if (v == btnAct)
        {
            ActualizarCategoria();
        }
    }

    private void ActualizarCategoria() {
        String ID = id.getText().toString();
        String NomAct = categoria.getText().toString();

        if(ID.isEmpty())
        {
            Toast.makeText(this, "Debe de rellenar los campos",Toast.LENGTH_SHORT).show();
        }
        else
        {
            //registrar a BD
            RequestParams requestParams = new RequestParams();
            requestParams.put("id_categoria",ID);
            requestParams.put("nom_categoria",NomAct);

            String url = servidorurl + "actualizar_categoria.php";

            AsyncHttpClient httpClient = new AsyncHttpClient();
            httpClient.post(url, requestParams, new AsyncHttpResponseHandler() {
                @Override
                public void onSuccess(int i, cz.msebera.android.httpclient.Header[] headers, byte[] bytes) {

                    String respuesta = new String(bytes);
                    if(respuesta.equals("Ok")) {
                        Toast.makeText(getApplicationContext(), "Categoría actualizada correctamente", Toast.LENGTH_SHORT).show();
                    } else {
                        Toast.makeText(getApplicationContext(), "Error al actualizar", Toast.LENGTH_SHORT).show();
                    }
                }
                @Override
                public void onFailure(int i, cz.msebera.android.httpclient.Header[] headers, byte[] bytes, Throwable throwable) {
                    Toast.makeText(getApplicationContext(),"Error al actualizar",Toast.LENGTH_SHORT).show();
                }
            });

        }
    }

    private void ConsultarCategoria() {

        String ID = id.getText().toString();

        if(ID.isEmpty())
        {
            Toast.makeText(this, "Debe ingresar el ID",Toast.LENGTH_SHORT).show();
        }
        else
        {
            //registrar a BD
            RequestParams requestParams = new RequestParams();
            requestParams.put("id_categoria",ID);

            String url = servidorurl + "consultar_categoria.php";

            AsyncHttpClient httpClient = new AsyncHttpClient();
            httpClient.post(url, requestParams, new AsyncHttpResponseHandler() {
                @Override
                public void onSuccess(int i, cz.msebera.android.httpclient.Header[] headers, byte[] bytes) {
                    try {
                        // Convertir respuesta a String
                        String response = new String(bytes);

                        // Parsear JSON
                        JSONObject json = new JSONObject(response);

                        // Colocar el nombre en el EditText edtNombreCat
                        String nombreCategoria = json.getString("nom_categoria");
                        categoria.setText(nombreCategoria);

                        Toast.makeText(getApplicationContext(), "Categoría encontrada", Toast.LENGTH_SHORT).show();

                    } catch (JSONException e) {
                        e.printStackTrace();
                        Toast.makeText(getApplicationContext(), "Error al procesar la respuesta", Toast.LENGTH_SHORT).show();
                    }
                }
                @Override
                public void onFailure(int i, cz.msebera.android.httpclient.Header[] headers, byte[] bytes, Throwable throwable) {
                    Toast.makeText(getApplicationContext(),"Error al registrar",Toast.LENGTH_SHORT).show();
                }
            });

        }

    }

}