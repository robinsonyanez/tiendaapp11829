package com.example.semana06_tienda.Productos;

import static com.example.semana06_tienda.Servidor.servidorurl;

import android.database.DataSetObserver;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.semana06_tienda.Categorias.Categoria;
import com.example.semana06_tienda.Marcas.Marca;
import com.example.semana06_tienda.R;
import com.loopj.android.http.AsyncHttpClient;
import com.loopj.android.http.AsyncHttpResponseHandler;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;

import cz.msebera.android.httpclient.Header;

public class ProductoRegistrar extends AppCompatActivity implements View.OnClickListener, AdapterView.OnItemSelectedListener {

    Spinner spCat, spMar;
    EditText etNomProd, etPcProd, etPvProd, etDesProd;
    Button btnRegProd;

    ArrayList<Marca> listMarca;
    ArrayList<Categoria> listCat;

    ArrayAdapter<Marca> adapterMarca;
    ArrayAdapter<Categoria> adapterCat;

    int idMarcaSeleccionada;
    int idCatSeleccionada;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_producto_registrar);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        spCat = findViewById(R.id.spCat);
        spMar = findViewById(R.id.spMar);
        etNomProd = findViewById(R.id.etNomProd);
        etPcProd = findViewById(R.id.etPcProd);
        etPvProd = findViewById(R.id.etPvProd);
        etDesProd = findViewById(R.id.etDesProd);
        btnRegProd = findViewById(R.id.button);
        btnRegProd.setOnClickListener(this);

        // Inicializar la lista y configurar el adaptador para el Spinner de Marcas
        listMarca = new ArrayList<>();
        adapterMarca = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, listMarca);
        spMar.setAdapter(adapterMarca);
        spMar.setOnItemSelectedListener(this);
        // Inicializar la lista y configurar el adaptador para el Spinner de Categorías
        listCat = new ArrayList<>();
        adapterCat = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, listCat);
        spCat.setAdapter(adapterCat);
        spCat.setOnItemSelectedListener(this);


        ConsultarMarca();
        ConsultarCategoria();

    }

    private void ConsultarMarca()
    {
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

                    adapterMarca.notifyDataSetChanged();

                } catch (JSONException e) {
                    Toast.makeText(getApplicationContext(), "Error en JSON", Toast.LENGTH_SHORT).show();
                }



            }

            @Override
            public void onFailure(int i, Header[] headers, byte[] bytes, Throwable throwable) {

            }
        });
    }

    private void ConsultarCategoria()
    {
        String url = servidorurl + "listar_categoria.php";
        AsyncHttpClient httpClient = new AsyncHttpClient();
        httpClient.post(url, new AsyncHttpResponseHandler() {

            @Override
            public void onSuccess(int i, Header[] headers, byte[] bytes) {

                try {
                    String respuesta = new String(bytes);
                    JSONArray jsonArray = new JSONArray(respuesta);

                    listCat.clear();

                    for (int x = 0; x < jsonArray.length(); x++)
                    {
                        JSONObject obj = jsonArray.getJSONObject(x);
                        int idMarca = obj.getInt("id_categoria");
                        String nomMarca = obj.getString("nom_categoria");


                        listCat.add(new Categoria(
                                idMarca,
                                nomMarca
                        ));

                    }

                    adapterCat.notifyDataSetChanged();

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
    public void onClick(View view) {
        if(view == btnRegProd)
        {
            String nomProd = etNomProd.getText().toString();
            String pcProd = etPcProd.getText().toString();
            String pvProd = etPvProd.getText().toString();
            String desProd = etDesProd.getText().toString();
            String idMarca = String.valueOf(idMarcaSeleccionada);
            String idCat = String.valueOf(idCatSeleccionada);

            RegistrarProducto(idCat, idMarca, nomProd, pcProd, pvProd, desProd);
        }
    }

    private void RegistrarProducto(String idCat, String idMarca, String nomProd, String pcProd, String pvProd, String desProd) {

    }

    @Override
    public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {
        if(adapterView==spMar)
        {
            Marca marcaSeleccionada = (Marca) adapterView.getItemAtPosition(i);
            // Guardar el ID de la marca
            idMarcaSeleccionada = marcaSeleccionada.getId();
            // Opcional: Mostrar un Toast para verificar
            Toast.makeText(getApplicationContext(), "ID Marca: " + idMarcaSeleccionada, Toast.LENGTH_SHORT).show();
        }
        else if(adapterView==spCat)
        {
            Categoria categoriaSeleccionada = (Categoria) adapterView.getItemAtPosition(i);
            // Guardar el ID de la marca
            idCatSeleccionada = categoriaSeleccionada.getId();
            // Opcional: Mostrar un Toast para verificar
            Toast.makeText(getApplicationContext(), "ID Categoria: " + idCatSeleccionada, Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    public void onNothingSelected(AdapterView<?> adapterView) {

    }
}