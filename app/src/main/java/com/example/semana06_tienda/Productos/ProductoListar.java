package com.example.semana06_tienda.Productos;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.semana06_tienda.R;

public class ProductoListar extends AppCompatActivity implements View.OnClickListener {

    ListView lstProd;
    Button btnRegProd;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_producto_listar);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        lstProd = findViewById(R.id.lstProd);
        btnRegProd = findViewById(R.id.btnRegProd);
        btnRegProd.setOnClickListener(this);

    }

    @Override
    public void onClick(View view) {
        if (view == btnRegProd) {
            Intent next = new Intent(ProductoListar.this, ProductoRegistrar.class);
            startActivity(next);
        }
    }
}