package com.udh.torneofacil.controller;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

import com.udh.torneofacil.R;

public class MainActivity extends AppCompatActivity {

    private Button btnVerEquipos, btnRegistrarEquipo, btnProgramarPartido;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnVerEquipos = findViewById(R.id.btnVerEquipos);
        btnRegistrarEquipo = findViewById(R.id.btnRegistrarEquipo);
        btnProgramarPartido = findViewById(R.id.btnProgramarPartido);

        btnVerEquipos.setOnClickListener(v -> abrir(EquiposActivity.class));
        btnRegistrarEquipo.setOnClickListener(v -> abrir(RegistroEquipoActivity.class));
        btnProgramarPartido.setOnClickListener(v -> abrir(ProgramarPartidoActivity.class));
        findViewById(R.id.btnVerPartidos).setOnClickListener(v -> abrir(PartidosActivity.class));
    }

    private void abrir(Class<?> destino) {
        startActivity(new Intent(this, destino));
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_principal, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.menuEquipos) {
            abrir(EquiposActivity.class);
            return true;
        } else if (id == R.id.menuRegistrar) {
            abrir(RegistroEquipoActivity.class);
            return true;
        } else if (id == R.id.menuPartido) {
            abrir(ProgramarPartidoActivity.class);
            return true;
        } else if (id == R.id.menuVerPartidos) {
            abrir(PartidosActivity.class);
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}