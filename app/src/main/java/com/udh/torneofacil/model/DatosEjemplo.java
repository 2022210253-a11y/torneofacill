package com.udh.torneofacil.model;

import java.util.ArrayList;
import java.util.List;

// Datos de prueba, todavia no hay base de datos
public class DatosEjemplo {

    public static List<Equipo> obtenerEquipos() {
        List<Equipo> lista = new ArrayList<>();
        lista.add(new Equipo("Los Halcones", "Fútbol", "Intermedio", 14));
        lista.add(new Equipo("Vóley Huánuco", "Vóley", "Principiante", 9));
        lista.add(new Equipo("Deportivo Amigos", "Futsal", "Avanzado", 10));
        lista.add(new Equipo("Titanes FC", "Fútbol", "Avanzado", 16));
        lista.add(new Equipo("Pumas del Barrio", "Básquet", "Principiante", 8));
        lista.add(new Equipo("Rayo Verde", "Futsal", "Intermedio", 11));
        return lista;
    }
}
