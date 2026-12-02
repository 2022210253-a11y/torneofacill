package com.udh.torneofacil.controller;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.udh.torneofacil.R;
import com.udh.torneofacil.logica.EquipoServicio;
import com.udh.torneofacil.model.Equipo;
import com.udh.torneofacil.view.EquipoAdapter;

import java.util.List;

public class EquiposActivity extends AppCompatActivity {

    private RecyclerView rvEquipos;
    private TextView tvVacio;
    private EquipoServicio servicio;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_equipos);
        setTitle(R.string.equipos_titulo);

        servicio = new EquipoServicio(this);
        rvEquipos = findViewById(R.id.rvEquipos);
        tvVacio = findViewById(R.id.tvVacio);
        rvEquipos.setLayoutManager(new LinearLayoutManager(this));
    }


    @Override
    protected void onResume() {
        super.onResume();
        List<Equipo> equipos = servicio.listar();
        rvEquipos.setAdapter(new EquipoAdapter(equipos, this::abrirDetalle));

        if (equipos.isEmpty()) {
            tvVacio.setVisibility(View.VISIBLE);
        } else {
            tvVacio.setVisibility(View.GONE);
        }
    }

    private void abrirDetalle(Equipo equipo) {
        Intent intent = new Intent(this, DetalleEquipoActivity.class);
        intent.putExtra("id", equipo.getId());
        startActivity(intent);
    }
}