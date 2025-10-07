package com.example.semana06_tienda.Categorias;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.semana06_tienda.R;

public class CategoriaLista extends AppCompatActivity implements View.OnClickListener {

    Button btnReg, btnEdita;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_categoria_lista);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.btnAct), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        btnReg = findViewById(R.id.btnRegistrar);
        btnEdita = findViewById(R.id.btnEdit);
        btnReg.setOnClickListener(this);
        btnEdita.setOnClickListener(this);


    }

    @Override
    public void onClick(View view) {
        if(view == btnReg){
            Intent t = new Intent(CategoriaLista.this, CategoriaCrear.class);
            startActivity(t);
        } else if (view == btnEdita)
        {
            Intent x = new Intent(CategoriaLista.this, CategoriaEditar.class);
            startActivity(x);
        }
    }
}