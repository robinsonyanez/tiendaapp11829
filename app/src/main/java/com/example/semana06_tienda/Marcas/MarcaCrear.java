package com.example.semana06_tienda.Marcas;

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

public class MarcaCrear extends AppCompatActivity implements View.OnClickListener {

    Button btnRegistrar;
    EditText txtNom , txtCol;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_marca_crear);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.btnAct), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        txtNom = findViewById(R.id.edtNomMarca);
        txtCol = findViewById(R.id.edtCol);

        btnRegistrar = findViewById(R.id.btnReg);
        btnRegistrar.setOnClickListener(this);


    }

    @Override
    public void onClick(View v) {
        if(v == btnRegistrar)
        {
            RegistrarMarca();
        }
    }

    private void RegistrarMarca() {
        String nom_Marca = txtNom.getText().toString();
        String col_Marca = txtCol.getText().toString();

        if(nom_Marca.isEmpty() || col_Marca.isEmpty())
        {
            Toast.makeText(this, "Debe completar el campo",Toast.LENGTH_SHORT).show();
        }
        else
        {
            //registrar a BD
            RequestParams requestParams = new RequestParams();
            requestParams.put("nom_Marca",nom_Marca);
            requestParams.put("col_Marca",col_Marca);

            String url = servidorurl + "registrar_marca.php";

            AsyncHttpClient httpClient = new AsyncHttpClient();
            httpClient.post(url, requestParams, new AsyncHttpResponseHandler() {
                @Override
                public void onSuccess(int i, cz.msebera.android.httpclient.Header[] headers, byte[] bytes) {
                    Toast.makeText(getApplicationContext(),"Registro exitoso",Toast.LENGTH_SHORT).show();
                }

                @Override
                public void onFailure(int i, cz.msebera.android.httpclient.Header[] headers, byte[] bytes, Throwable throwable) {
                    Toast.makeText(getApplicationContext(),"Error al registrar",Toast.LENGTH_SHORT).show();
                }
            });

            LimpiarCampos();
        }
    }
    private void LimpiarCampos() {

        txtNom.setText("");
        txtCol.setText("");
    }
}