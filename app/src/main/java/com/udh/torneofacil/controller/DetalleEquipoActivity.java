package com.udh.torneofacil.controller;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.udh.torneofacil.R;
import com.udh.torneofacil.logica.EquipoServicio;
import com.udh.torneofacil.model.Equipo;

public class DetalleEquipoActivity extends AppCompatActivity {

    private EquipoServicio servicio;
    private Equipo equipo;
    private int idEquipo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detalle_equipo);
        setTitle(R.string.detalle_titulo);

        servicio = new EquipoServicio(this);
        idEquipo = getIntent().getIntExtra("id", -1);

        Button btnEliminar = findViewById(R.id.btnEliminar);
        btnEliminar.setOnClickListener(v -> confirmarEliminar());

        findViewById(R.id.btnEditar).setOnClickListener(v -> {
            Intent intent = new Intent(this, RegistroEquipoActivity.class);
            intent.putExtra("id", equipo.getId());
            startActivity(intent);
        });
    }

    // se vuelve a cargar al regresar de editar, para mostrar los datos nuevos
    @Override
    protected void onResume() {
        super.onResume();
        equipo = servicio.buscarPorId(idEquipo);

        if (equipo == null) {
            finish();
            return;
        }

        ((TextView) findViewById(R.id.tvNombreDetalle)).setText(equipo.getNombre());
        ((TextView) findViewById(R.id.tvDeporteDetalle))
                .setText(getString(R.string.detalle_deporte, equipo.getDeporte()));
        ((TextView) findViewById(R.id.tvNivelDetalle))
                .setText(getString(R.string.detalle_nivel, equipo.getNivel()));
        ((TextView) findViewById(R.id.tvIntegrantesDetalle))
                .setText(getString(R.string.detalle_integrantes, equipo.getIntegrantes()));
    }

    private void confirmarEliminar() {
        new AlertDialog.Builder(this)
                .setTitle(R.string.dialogo_eliminar_titulo)
                .setMessage(R.string.dialogo_eliminar_mensaje)
                .setNegativeButton(R.string.dialogo_cancelar, null)
                .setPositiveButton(R.string.dialogo_confirmar, (dialogo, cual) -> {
                    servicio.eliminar(equipo);
                    Toast.makeText(this, R.string.msg_equipo_eliminado, Toast.LENGTH_SHORT).show();
                    finish();
                })
                .show();
    }
}