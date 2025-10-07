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

import cz.msebera.android.httpclient.Header;

public class ClienteCrear extends AppCompatActivity implements View.OnClickListener{

    Button btnRegCli;
    EditText txtNom,txtAp,txtAm,txtDni,txtCor,txtCel,txtDir,txtUser,txtContra;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_cliente_crear);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        txtNom = findViewById(R.id.edtNomCli);
        txtAp = findViewById(R.id.edtApCli);
        txtAm = findViewById(R.id.edtAmaCli);
        txtDni = findViewById(R.id.edtDocuCli);
        txtCor = findViewById(R.id.edtCorCli);
        txtCel = findViewById(R.id.edtCelCli);
        txtDir = findViewById(R.id.edtDirCli);
        txtUser = findViewById(R.id.edtUserCli);
        txtContra = findViewById(R.id.edtPassCli);

        btnRegCli = findViewById(R.id.btnRegCli);
        btnRegCli.setOnClickListener(this);
    }

    @Override
    public void onClick(View v) {
        if(v == btnRegCli)
        {
            RegistrarCliente();
        }
    }

    private void RegistrarCliente() {
        String nom_Cli = txtNom.getText().toString();
        String ap_Cli = txtAp.getText().toString();
        String am_Cli = txtAm.getText().toString();
        String dni_Cli = txtDni.getText().toString();
        String cor_Cli = txtCor.getText().toString();
        String cel_Cli = txtCel.getText().toString();
        String dir_Cli = txtDir.getText().toString();
        String user_Cli = txtUser.getText().toString();
        String pass_Cli = txtContra.getText().toString();


        if(nom_Cli.isEmpty() || ap_Cli.isEmpty()|| am_Cli.isEmpty()|| dni_Cli.isEmpty()|| cor_Cli.isEmpty()|| cel_Cli.isEmpty()|| dir_Cli.isEmpty()|| user_Cli.isEmpty()|| pass_Cli.isEmpty())
        {
            Toast.makeText(this, "Debe completar el campo",Toast.LENGTH_SHORT).show();
        }
        else
        {
            //registrar a BD
            RequestParams requestParams = new RequestParams();
            requestParams.put("nom_Cli",nom_Cli);
            requestParams.put("ap_Cli",ap_Cli);
            requestParams.put("am_Cli",am_Cli);
            requestParams.put("dni_Cli",dni_Cli);
            requestParams.put("cor_Cli",cor_Cli);
            requestParams.put("cel_Cli",cel_Cli);
            requestParams.put("dir_Cli",dir_Cli);
            requestParams.put("user_Cli",user_Cli);
            requestParams.put("pass_Cli",pass_Cli);


            String url = servidorurl + "registrar_cliente.php";

            AsyncHttpClient httpClient = new AsyncHttpClient();
            httpClient.post(url, requestParams, new AsyncHttpResponseHandler() {
                @Override
                public void onSuccess(int i, Header[] headers, byte[] bytes) {
                    Toast.makeText(getApplicationContext(),"Registro exitoso",Toast.LENGTH_SHORT).show();
                }

                @Override
                public void onFailure(int i, Header[] headers, byte[] bytes, Throwable throwable) {
                    Toast.makeText(getApplicationContext(),"Error al registrar",Toast.LENGTH_SHORT).show();
                }
            });
            LimpiarCampos();
        }

    }
    private void LimpiarCampos() {

        txtNom.setText("");
        txtAp.setText("");
        txtAm.setText("");
        txtDni.setText("");
        txtCor.setText("");
        txtCel.setText("");
        txtDir.setText("");
        txtUser.setText("");
        txtContra.setText("");
    }
}