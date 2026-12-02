package com.udh.torneofacil.model;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import java.util.List;

@Dao
public interface PartidoDao {

    @Insert
    void insertar(Partido partido);

    @Query("SELECT * FROM partido ORDER BY fecha")
    List<Partido> obtenerTodos();

    // cuantos partidos tiene un equipo (como local o visitante) en esa fecha
    @Query("SELECT COUNT(*) FROM partido WHERE fecha = :fecha "
            + "AND (equipoLocalId = :equipoId OR equipoVisitanteId = :equipoId)")
    int contarEnFecha(int equipoId, String fecha);
}
