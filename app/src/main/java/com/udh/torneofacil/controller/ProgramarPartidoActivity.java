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
import com.udh.torneofacil.logica.EquipoServicio;
import com.udh.torneofacil.logica.PartidoServicio;
import com.udh.torneofacil.model.Equipo;

import java.util.ArrayList;
import java.util.List;

public class ProgramarPartidoActivity extends AppCompatActivity {

    private Spinner spLocal, spVisitante;
    private EditText etFecha, etLugar;
    private Switch swRecordatorio;
    private Button btnProgramar;
    private PartidoServicio partidoServicio;
    private List<Equipo> equipos;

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

        partidoServicio = new PartidoServicio(this);

        // los equipos salen de la base de datos
        equipos = new EquipoServicio(this).listar();
        if (equipos.size() < 2) {
            Toast.makeText(this, R.string.error_pocos_equipos, Toast.LENGTH_LONG).show();
            finish();
            return;
        }

        List<String> nombres = new ArrayList<>();
        for (Equipo e : equipos) {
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

        Equipo local = equipos.get(spLocal.getSelectedItemPosition());
        Equipo visitante = equipos.get(spVisitante.getSelectedItemPosition());

        // las reglas del partido las revisa el servicio
        int resultado = partidoServicio.programar(local.getId(), visitante.getId(),
                fecha, lugar, swRecordatorio.isChecked());

        if (resultado == PartidoServicio.MISMO_EQUIPO) {
            Toast.makeText(this, R.string.error_mismo_equipo, Toast.LENGTH_SHORT).show();
        } else if (resultado == PartidoServicio.EQUIPO_OCUPADO) {
            Toast.makeText(this, R.string.error_equipo_ocupado, Toast.LENGTH_LONG).show();
        } else {
            Toast.makeText(this, R.string.msg_partido_programado, Toast.LENGTH_LONG).show();
            finish();
        }
    }
}