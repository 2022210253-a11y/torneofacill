package com.udh.torneofacil.model;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "equipo")
public class Equipo {

    @PrimaryKey(autoGenerate = true)
    private int id;
    private String nombre;
    private String deporte;
    private String nivel;
    private int integrantes;

    public Equipo(String nombre, String deporte, String nivel, int integrantes) {
        this.nombre = nombre;
        this.deporte = deporte;
        this.nivel = nivel;
        this.integrantes = integrantes;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getDeporte() { return deporte; }
    public void setDeporte(String deporte) { this.deporte = deporte; }

    public String getNivel() { return nivel; }
    public void setNivel(String nivel) { this.nivel = nivel; }

    public int getIntegrantes() { return integrantes; }
    public void setIntegrantes(int integrantes) { this.integrantes = integrantes; }
}