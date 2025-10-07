package com.example.semana06_tienda.Marcas;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import com.example.semana06_tienda.R;

import java.util.ArrayList;

public class Marca_Adapter extends BaseAdapter {
    private Context context;
    private ArrayList<Marca> listaMarcas;

    public Marca_Adapter(Context context, ArrayList<Marca> listaMarcas) {
        this.context = context;
        this.listaMarcas = listaMarcas;
    }

    @Override
    public int getCount() {
        return listaMarcas.size();
    }

    @Override
    public Object getItem(int i) {
        return listaMarcas.get(i);
    }

    @Override
    public long getItemId(int i) {
        return listaMarcas.get(i).getId();
    }

    @Override
    public View getView(int i, View view, ViewGroup viewGroup) {
        Marca_Adapter.ViewHolder vh;

        if(view == null) {
            view = LayoutInflater.from(context).inflate(R.layout.item_marca, viewGroup, false);
            vh = new Marca_Adapter.ViewHolder();
            vh.tvIdMarca = view.findViewById(R.id.tvIdMarca);
            vh.tvNomMarca = view.findViewById(R.id.tvNomMarca);
            vh.tvColMarca = view.findViewById(R.id.tvColMarca);
            view.setTag(vh);
        } else {
            vh = (Marca_Adapter.ViewHolder) view.getTag();
        }

        Marca c = listaMarcas.get(i);
        vh.tvIdMarca.setText(String.valueOf(c.getId()));
        vh.tvNomMarca.setText("Nombres:  " +c.getNom() );
        vh.tvColMarca.setText("Col: " + c.getCol() );

        return view;
    }

    public class ViewHolder {
        TextView tvIdMarca,tvNomMarca,tvColMarca;
    }
}
