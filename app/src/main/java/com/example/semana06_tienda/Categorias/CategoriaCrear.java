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

public class CategoriaCrear extends AppCompatActivity implements View.OnClickListener {

    Button btnReg;
    EditText Cat_Nombre;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_categoria_crear);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.btnAct), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Cat_Nombre = findViewById(R.id.edtNom);
        btnReg = findViewById(R.id.btnRegCat);
        btnReg.setOnClickListener(this);


    }

    @Override
    public void onClick(View view) {

        if( view == btnReg){
            Registrar_Categoria();
        }
    }

    private void Registrar_Categoria() {

        String nom = Cat_Nombre.getText().toString();

        if(nom.isEmpty())
        {
            Toast.makeText(this, "Debe completar el campo",Toast.LENGTH_SHORT).show();
        }
        else
        {
            //registrar a BD
            RequestParams requestParams = new RequestParams();
            requestParams.put("nom_cat",nom);

            String url = servidorurl + "registrar_categoria.php";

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
        Cat_Nombre.setText("");
    }
}
