package com.udh.torneofacil.controller;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.udh.torneofacil.R;

public class DetalleEquipoActivity extends AppCompatActivity {

    private TextView tvNombreDetalle, tvDeporteDetalle, tvNivelDetalle, tvIntegrantesDetalle;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detalle_equipo);
        setTitle(R.string.detalle_titulo);

        tvNombreDetalle = findViewById(R.id.tvNombreDetalle);
        tvDeporteDetalle = findViewById(R.id.tvDeporteDetalle);
        tvNivelDetalle = findViewById(R.id.tvNivelDetalle);
        tvIntegrantesDetalle = findViewById(R.id.tvIntegrantesDetalle);

        // datos que mandó la lista con putExtra
        String nombre = getIntent().getStringExtra("nombre");
        String deporte = getIntent().getStringExtra("deporte");
        String nivel = getIntent().getStringExtra("nivel");
        int integrantes = getIntent().getIntExtra("integrantes", 0);

        tvNombreDetalle.setText(nombre);
        tvDeporteDetalle.setText(getString(R.string.detalle_deporte, deporte));
        tvNivelDetalle.setText(getString(R.string.detalle_nivel, nivel));
        tvIntegrantesDetalle.setText(getString(R.string.detalle_integrantes, integrantes));
    }
}