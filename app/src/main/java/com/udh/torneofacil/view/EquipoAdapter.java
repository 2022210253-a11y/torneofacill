package com.udh.torneofacil.view;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.udh.torneofacil.R;
import com.udh.torneofacil.model.Equipo;

import java.util.List;

public class EquipoAdapter extends RecyclerView.Adapter<EquipoAdapter.EquipoViewHolder> {

    public interface AlPulsar {
        void equipoPulsado(Equipo equipo);
    }

    private List<Equipo> equipos;
    private AlPulsar listener;

    public EquipoAdapter(List<Equipo> equipos, AlPulsar listener) {
        this.equipos = equipos;
        this.listener = listener;
    }

    @NonNull
    @Override
    public EquipoViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View vista = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_equipo, parent, false);
        return new EquipoViewHolder(vista);
    }

    @Override
    public void onBindViewHolder(@NonNull EquipoViewHolder holder, int position) {
        Equipo equipo = equipos.get(position);
        holder.tvNombreFila.setText(equipo.getNombre());
        holder.tvInfoFila.setText(holder.itemView.getContext()
                .getString(R.string.fila_info, equipo.getDeporte(), equipo.getIntegrantes()));
        holder.itemView.setOnClickListener(v -> listener.equipoPulsado(equipo));
    }

    @Override
    public int getItemCount() {
        return equipos.size();
    }

    static class EquipoViewHolder extends RecyclerView.ViewHolder {
        TextView tvNombreFila;
        TextView tvInfoFila;

        EquipoViewHolder(@NonNull View itemView) {
            super(itemView);
            tvNombreFila = itemView.findViewById(R.id.tvNombreFila);
            tvInfoFila = itemView.findViewById(R.id.tvInfoFila);
        }
    }
}