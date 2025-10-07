package com.example.semana06_tienda;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.semana06_tienda.Categorias.CategoriaLista;
import com.example.semana06_tienda.Clientes.ClienteLista;
import com.example.semana06_tienda.Marcas.Marca_Lista;
import com.example.semana06_tienda.Productos.ProductoListar;
import com.example.semana06_tienda.Proveedores.ProveedorLista;

public class MainActivity extends AppCompatActivity implements View.OnClickListener {

     Button btnCategoria,btnMarca,btnProductos,btnCliente, btnProveedores;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.btnAct), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        btnCategoria = findViewById(R.id.btnCat);
        btnCategoria.setOnClickListener(this);
        btnMarca = findViewById(R.id.btnMarca);
        btnMarca.setOnClickListener(this);
        btnProductos = findViewById(R.id.btnProd);
        btnProductos.setOnClickListener(this);
        btnCliente = findViewById(R.id.btnCli);
        btnCliente.setOnClickListener(this);
        btnProveedores = findViewById(R.id.btnProv);
        btnProveedores.setOnClickListener(this);
    }

    @Override
    public void onClick(View view) {
            if(view == btnCategoria) {
                Intent next = new Intent(MainActivity.this, CategoriaLista.class);
                startActivity(next);
            } else if (view == btnMarca) {
                Intent next = new Intent(MainActivity.this, Marca_Lista.class);
                startActivity(next);
            } else if (view == btnProductos) {
                Intent next = new Intent(MainActivity.this, ProductoListar.class);
                startActivity(next);
            }else if (view == btnProveedores) {
                Intent next = new Intent(MainActivity.this, ProveedorLista.class);
                startActivity(next);
            }else if (view == btnCliente) {
                Intent next = new Intent(MainActivity.this, ClienteLista.class);
                startActivity(next);
            }
    }
}