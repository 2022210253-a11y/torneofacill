package com.udh.torneofacil.model;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface EquipoDao {

    @Insert
    void insertar(Equipo equipo);

    @Query("SELECT * FROM equipo ORDER BY nombre")
    List<Equipo> obtenerTodos();

    @Query("SELECT * FROM equipo WHERE nombre = :nombre COLLATE NOCASE LIMIT 1")
    Equipo buscarPorNombre(String nombre);

    @Query("SELECT * FROM equipo WHERE id = :id LIMIT 1")
    Equipo buscarPorId(int id);

    @Update
    void actualizar(Equipo equipo);

    @Delete
    void eliminar(Equipo equipo);

}