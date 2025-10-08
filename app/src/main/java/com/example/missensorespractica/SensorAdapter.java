package com.example.missensorespractica;

import android.hardware.Sensor;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class SensorAdapter extends RecyclerView.Adapter<SensorAdapter.ViewHolder> {

    List<Sensor> listaSensores;

    public SensorAdapter(List<Sensor> listaSensores) {
        this.listaSensores = listaSensores;
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View vista = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_sensor, parent, false);
        return new ViewHolder(vista);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {
        Sensor s = listaSensores.get(position);
        holder.txtNombre.setText(s.getName());
        holder.txtTipo.setText("Tipo: " + s.getType());         // simple: numérico
        holder.txtProveedor.setText("Proveedor: " + s.getVendor());
        holder.txtVersion.setText("Versión: " + s.getVersion());
    }

    @Override
    public int getItemCount() {
        return listaSensores.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView txtNombre, txtTipo, txtProveedor, txtVersion;

        public ViewHolder(View itemView) {
            super(itemView);
            txtNombre = itemView.findViewById(R.id.txtNombre);
            txtTipo = itemView.findViewById(R.id.txtTipo);
            txtProveedor = itemView.findViewById(R.id.txtProveedor);
            txtVersion = itemView.findViewById(R.id.txtVersion);
        }
    }
}
