package com.udh.torneofacil.controller;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Switch;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.udh.torneofacil.R;
import com.udh.torneofacil.model.DatosEjemplo;
import com.udh.torneofacil.model.Equipo;

import java.util.ArrayList;
import java.util.List;

public class ProgramarPartidoActivity extends AppCompatActivity {

    private Spinner spLocal, spVisitante;
    private EditText etFecha, etLugar;
    private Switch swRecordatorio;
    private Button btnProgramar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_programar_partido);
        setTitle(R.string.partido_titulo);

        spLocal = findViewById(R.id.spLocal);
        spVisitante = findViewById(R.id.spVisitante);
        etFecha = findViewById(R.id.etFecha);
        etLugar = findViewById(R.id.etLugar);
        swRecordatorio = findViewById(R.id.swRecordatorio);
        btnProgramar = findViewById(R.id.btnProgramar);

        // los nombres de los equipos salen de la lista de ejemplo
        List<String> nombres = new ArrayList<>();
        for (Equipo e : DatosEjemplo.obtenerEquipos()) {
            nombres.add(e.getNombre());
        }
        ArrayAdapter<String> adaptador = new ArrayAdapter<>(
                this, android.R.layout.simple_spinner_dropdown_item, nombres);
        spLocal.setAdapter(adaptador);
        spVisitante.setAdapter(adaptador);

        btnProgramar.setOnClickListener(v -> programar());
    }

    private void programar() {
        String fecha = etFecha.getText().toString().trim();
        String lugar = etLugar.getText().toString().trim();

        if (fecha.isEmpty()) {
            etFecha.setError(getString(R.string.error_fecha_vacia));
            return;
        }
        if (lugar.isEmpty()) {
            etLugar.setError(getString(R.string.error_lugar_vacio));
            return;
        }
        if (spLocal.getSelectedItemPosition() == spVisitante.getSelectedItemPosition()) {
            Toast.makeText(this, R.string.error_mismo_equipo, Toast.LENGTH_SHORT).show();
            return;
        }

        Toast.makeText(this, R.string.msg_partido_programado, Toast.LENGTH_LONG).show();
        finish();
    }
}