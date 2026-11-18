package com.udh.torneofacil.controller;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.Switch;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.udh.torneofacil.R;

public class RegistroEquipoActivity extends AppCompatActivity {

    private EditText etNombreEquipo;
    private Spinner spDeporte;
    private RadioGroup rgNivel;
    private Switch swNotificaciones;
    private CheckBox cbReglas;
    private Button btnGuardarEquipo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_registro_equipo);
        setTitle(R.string.registro_titulo);

        etNombreEquipo = findViewById(R.id.etNombreEquipo);
        spDeporte = findViewById(R.id.spDeporte);
        rgNivel = findViewById(R.id.rgNivel);
        swNotificaciones = findViewById(R.id.swNotificaciones);
        cbReglas = findViewById(R.id.cbReglas);
        btnGuardarEquipo = findViewById(R.id.btnGuardarEquipo);

        ArrayAdapter<CharSequence> adaptador = ArrayAdapter.createFromResource(
                this, R.array.deportes, android.R.layout.simple_spinner_item);
        adaptador.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spDeporte.setAdapter(adaptador);

        btnGuardarEquipo.setOnClickListener(v -> guardar());
    }

    private void guardar() {
        String nombre = etNombreEquipo.getText().toString().trim();

        if (nombre.isEmpty()) {
            etNombreEquipo.setError(getString(R.string.error_nombre_vacio));
            return;
        }
        if (rgNivel.getCheckedRadioButtonId() == -1) {
            Toast.makeText(this, R.string.error_nivel, Toast.LENGTH_SHORT).show();
            return;
        }
        if (!cbReglas.isChecked()) {
            Toast.makeText(this, R.string.error_reglas, Toast.LENGTH_SHORT).show();
            return;
        }

        // por ahora no se guarda nada, solo avisamos
        Toast.makeText(this, R.string.msg_equipo_guardado, Toast.LENGTH_LONG).show();
        finish();
    }
}
