package com.udh.torneofacil.controller;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.udh.torneofacil.R;
import com.udh.torneofacil.model.DatosEjemplo;
import com.udh.torneofacil.model.Equipo;
import com.udh.torneofacil.view.EquipoAdapter;

import java.util.List;

public class EquiposActivity extends AppCompatActivity {

    private RecyclerView rvEquipos;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_equipos);
        setTitle(R.string.equipos_titulo);

        rvEquipos = findViewById(R.id.rvEquipos);
        rvEquipos.setLayoutManager(new LinearLayoutManager(this));

        List<Equipo> equipos = DatosEjemplo.obtenerEquipos();
        rvEquipos.setAdapter(new EquipoAdapter(equipos, equipo -> abrirDetalle(equipo)));
    }

    private void abrirDetalle(Equipo equipo) {
        Intent intent = new Intent(this, DetalleEquipoActivity.class);
        intent.putExtra("nombre", equipo.getNombre());
        intent.putExtra("deporte", equipo.getDeporte());
        intent.putExtra("nivel", equipo.getNivel());
        intent.putExtra("integrantes", equipo.getIntegrantes());
        startActivity(intent);
    }
}
