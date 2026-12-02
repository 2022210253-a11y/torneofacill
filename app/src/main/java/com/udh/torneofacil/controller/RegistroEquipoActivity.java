package com.udh.torneofacil.controller;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.Switch;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.udh.torneofacil.R;
import com.udh.torneofacil.logica.EquipoServicio;
import com.udh.torneofacil.model.Equipo;

public class RegistroEquipoActivity extends AppCompatActivity {

    private EditText etNombreEquipo, etIntegrantes;
    private Spinner spDeporte;
    private RadioGroup rgNivel;
    private Switch swNotificaciones;
    private CheckBox cbReglas;
    private Button btnGuardarEquipo;
    private EquipoServicio servicio;
    private Equipo equipoEditar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_registro_equipo);
        setTitle(R.string.registro_titulo);

        servicio = new EquipoServicio(this);

        etNombreEquipo = findViewById(R.id.etNombreEquipo);
        etIntegrantes = findViewById(R.id.etIntegrantes);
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

        // modo edicion: si llega un id, se cargan los datos del equipo en el formulario
        int idEditar = getIntent().getIntExtra("id", -1);
        if (idEditar != -1) {
            equipoEditar = servicio.buscarPorId(idEditar);
        }
        if (equipoEditar != null) {
            setTitle(R.string.registro_titulo_editar);
            btnGuardarEquipo.setText(R.string.btn_actualizar_equipo);
            cbReglas.setChecked(true);
            etNombreEquipo.setText(equipoEditar.getNombre());
            etIntegrantes.setText(String.valueOf(equipoEditar.getIntegrantes()));
            for (int i = 0; i < spDeporte.getCount(); i++) {
                if (spDeporte.getItemAtPosition(i).toString().equals(equipoEditar.getDeporte())) {
                    spDeporte.setSelection(i);
                }
            }
            for (int i = 0; i < rgNivel.getChildCount(); i++) {
                RadioButton rb = (RadioButton) rgNivel.getChildAt(i);
                if (rb.getText().toString().equals(equipoEditar.getNivel())) {
                    rb.setChecked(true);
                }
            }
        }
    }

    private void guardar() {
        String nombre = etNombreEquipo.getText().toString().trim();
        String textoIntegrantes = etIntegrantes.getText().toString().trim();

        if (nombre.isEmpty()) {
            etNombreEquipo.setError(getString(R.string.error_nombre_vacio));
            return;
        }
        if (textoIntegrantes.isEmpty()) {
            etIntegrantes.setError(getString(R.string.error_integrantes));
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

        String deporte = spDeporte.getSelectedItem().toString();
        RadioButton elegido = findViewById(rgNivel.getCheckedRadioButtonId());
        String nivel = elegido.getText().toString();
        int integrantes = Integer.parseInt(textoIntegrantes);

        // las reglas del torneo las revisa el servicio
        int resultado = (equipoEditar == null)
                ? servicio.registrar(nombre, deporte, nivel, integrantes)
                : servicio.actualizar(equipoEditar, nombre, deporte, nivel, integrantes);

        if (resultado == EquipoServicio.INTEGRANTES_INVALIDOS) {
            etIntegrantes.setError(getString(R.string.error_integrantes));
        } else if (resultado == EquipoServicio.NOMBRE_REPETIDO) {
            etNombreEquipo.setError(getString(R.string.error_equipo_repetido));
        } else {
            Toast.makeText(this, equipoEditar == null ? R.string.msg_equipo_guardado
                    : R.string.msg_equipo_actualizado, Toast.LENGTH_LONG).show();
            finish();
        }
    }
}