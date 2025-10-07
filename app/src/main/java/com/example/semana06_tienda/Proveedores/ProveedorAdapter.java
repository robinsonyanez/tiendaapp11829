package com.example.semana06_tienda.Proveedores;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import com.example.semana06_tienda.R;

import java.util.ArrayList;

public class ProveedorAdapter extends BaseAdapter {
    private Context context;
    private ArrayList<Proveedor> listaProveedores;

    public ProveedorAdapter( Context context,ArrayList<Proveedor> listaProveedores) {
        this.context = context;
        this.listaProveedores = listaProveedores;

    }

    @Override
    public int getCount() {
        return listaProveedores.size();
    }

    @Override
    public Object getItem(int i) {
        return listaProveedores.get(i);
    }

    @Override
    public long getItemId(int i) {
        return listaProveedores.get(i).getId();
    }

    @Override
    public View getView(int i, View view, ViewGroup viewGroup) {
        ProveedorAdapter.ViewHolder vh;

        if(view == null) {
            view = LayoutInflater.from(context).inflate(R.layout.item_proveedor, viewGroup, false);
            vh = new ProveedorAdapter.ViewHolder();
            vh.txtIdProv = view.findViewById(R.id.tvIdProv);
            vh.txtNomProv = view.findViewById(R.id.tvNomProv);
            vh.txtRucProv = view.findViewById(R.id.tvRucProv);
            vh.txtCelProv = view.findViewById(R.id.tvCelProv);
            vh.txtEmailProv = view.findViewById(R.id.tvEmailProv);
            vh.txtDirProv = view.findViewById(R.id.tvDirProv);
            view.setTag(vh);
        } else {
            vh = (ProveedorAdapter.ViewHolder) view.getTag();
        }

        Proveedor p = listaProveedores.get(i);
        vh.txtIdProv.setText(String.valueOf(p.getId()));
        vh.txtNomProv.setText("Nombres:  " +p.getNom() );
        vh.txtRucProv.setText("Ruc: " + p.getRuc() );
        vh.txtCelProv.setText("Celular:  " +p.getCel() );
        vh.txtEmailProv.setText("Email:  " +p.getEmail() );
        vh.txtDirProv.setText("Dirección:  " +p.getDir() );

        return view;
    }
    public class ViewHolder {
        TextView txtNomProv, txtRucProv,txtCelProv,txtEmailProv,txtDirProv,txtIdProv;
    }
}
