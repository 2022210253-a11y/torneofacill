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

public class EquipoAdapter extends RecyclerView.Adapter<EquipoAdapter.Fila> {

    public interface AlPulsar {
        void alPulsar(Equipo equipo);
    }

    private final List<Equipo> lista;
    private final AlPulsar oyente;

    public EquipoAdapter(List<Equipo> lista, AlPulsar oyente) {
        this.lista = lista;
        this.oyente = oyente;
    }

    @NonNull
    @Override
    public Fila onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View vista = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_equipo, parent, false);
        return new Fila(vista);
    }

    @Override
    public void onBindViewHolder(@NonNull Fila fila, int posicion) {
        Equipo equipo = lista.get(posicion);
        fila.tvNombre.setText(equipo.getNombre());
        fila.tvInfo.setText(equipo.getDeporte() + " · " + equipo.getIntegrantes() + " integrantes");
        fila.itemView.setOnClickListener(v -> oyente.alPulsar(equipo));
    }

    @Override
    public int getItemCount() {
        return lista.size();
    }

    static class Fila extends RecyclerView.ViewHolder {
        TextView tvNombre, tvInfo;

        Fila(View vista) {
            super(vista);
            tvNombre = vista.findViewById(R.id.tvNombreFila);
            tvInfo = vista.findViewById(R.id.tvInfoFila);
        }
    }
}