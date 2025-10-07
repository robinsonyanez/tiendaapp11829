package com.example.semana06_tienda.Clientes;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import com.example.semana06_tienda.R;

import java.util.ArrayList;

public class ClienteAdapter extends BaseAdapter {

    private Context context;
    private ArrayList<Cliente> listaClientes;

    public ClienteAdapter(Context context, ArrayList<Cliente> listaClientes) {
        this.context = context;
        this.listaClientes = listaClientes;
    }


    @Override
    public int getCount() {
        return listaClientes.size();
    }

    @Override
    public Object getItem(int i) {
        return listaClientes.get(i);
    }

    @Override
    public long getItemId(int i) {
        return listaClientes.get(i).getId();
    }

    @Override
    public View getView(int i, View view, ViewGroup viewGroup) {
        ClienteAdapter.ViewHolder vh;

        if(view == null) {
            view = LayoutInflater.from(context).inflate(R.layout.item_cliente, viewGroup, false);
            vh = new ClienteAdapter.ViewHolder();
            vh.tvItemId= view.findViewById(R.id.tvItemId);
            vh.tvItemNom = view.findViewById(R.id.tvItemNom);
            vh.tvItemDocu = view.findViewById(R.id.tvItemDocu);
            vh.tvItemCor = view.findViewById(R.id.tvItemCor);
            vh.tvItemCel = view.findViewById(R.id.tvItemCel);
            vh.tvItemDir = view.findViewById(R.id.tvItemDir);
            vh.tvItemUser = view.findViewById(R.id.tvItemUser);
            vh.tvItemPass = view.findViewById(R.id.tvItemPass);
            view.setTag(vh);
        } else {
            vh = (ClienteAdapter.ViewHolder) view.getTag();
        }

        Cliente cl = listaClientes.get(i);
        vh.tvItemId.setText(String.valueOf(cl.getId()));
        vh.tvItemNom.setText("Nombres y Apellidos: "+cl.getNom()+" "+cl.getAp()+" "+cl.getAm());
        vh.tvItemDocu.setText("Dni°: "+cl.getDni());
        vh.tvItemCor.setText("Correo: "+cl.getCor());
        vh.tvItemCel.setText("Celular: " + cl.getCel());
        vh.tvItemDir.setText("Dirección: "+cl.getDir());
        vh.tvItemUser.setText("Usuario: "+cl.getUser());
        vh.tvItemPass.setText("Contraseña: "+cl.getPass());

        return view;
    }
    public class ViewHolder {
        TextView tvItemId, tvItemNom,tvItemCor,tvItemCel,tvItemDir,tvItemUser, tvItemPass, tvItemDocu;
    }
}
