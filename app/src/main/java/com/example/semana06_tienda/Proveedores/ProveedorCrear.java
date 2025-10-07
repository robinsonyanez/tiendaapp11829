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

public class ProveedorCrear extends AppCompatActivity implements View.OnClickListener{

    Button btnRegP;
    EditText txtNom,txtRuc,txtCel,txtCor,txtDir;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_proveedor_crear);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        txtNom = findViewById(R.id.edtNomP);
        txtRuc = findViewById(R.id.edtRucP);
        txtCel = findViewById(R.id.edtCelP);
        txtCor = findViewById(R.id.edtCorP);
        txtDir = findViewById(R.id.edtDirP);

        btnRegP = findViewById(R.id.btnRegP);
        btnRegP.setOnClickListener(this);

    }

    @Override
    public void onClick(View v) {
        if(v == btnRegP)
        {
            RegistrarProveedor();
        }
    }

    private void RegistrarProveedor() {
        String nom_Prov = txtNom.getText().toString();
        String ruc_Prov = txtRuc.getText().toString();
        String cel_Prov = txtCel.getText().toString();
        String cor_Prov = txtCor.getText().toString();
        String dir_Prov = txtDir.getText().toString();

        if(nom_Prov.isEmpty() || ruc_Prov.isEmpty()|| cel_Prov.isEmpty()|| cor_Prov.isEmpty()|| dir_Prov.isEmpty())
        {
            Toast.makeText(this, "Debe completar el campo",Toast.LENGTH_SHORT).show();
        }
        else
        {
            //registrar a BD
            RequestParams requestParams = new RequestParams();
            requestParams.put("nom_Prov",nom_Prov);
            requestParams.put("ruc_Prov",ruc_Prov);
            requestParams.put("cel_Prov",cel_Prov);
            requestParams.put("cor_Prov",cor_Prov);
            requestParams.put("dir_Prov",dir_Prov);


            String url = servidorurl + "registrar_proveedor.php";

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
        txtRuc.setText("");
        txtCel.setText("");
        txtCor.setText("");
        txtDir.setText("");
    }
}