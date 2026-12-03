package com.udh.torneofacil.controller;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.udh.torneofacil.R;
import com.udh.torneofacil.logica.PartidoServicio;

import java.util.List;

public class PartidosActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_partidos);
        setTitle(R.string.partidos_titulo);

        ListView lvPartidos = findViewById(R.id.lvPartidos);
        TextView tvVacio = findViewById(R.id.tvVacioPartidos);

        List<String> filas = new PartidoServicio(this).listarTexto();
        lvPartidos.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, filas));
        tvVacio.setVisibility(filas.isEmpty() ? android.view.View.VISIBLE : android.view.View.GONE);
    }
}
