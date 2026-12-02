package com.udh.torneofacil.logica;

import android.content.Context;

import com.udh.torneofacil.model.AppDatabase;
import com.udh.torneofacil.model.Equipo;
import com.udh.torneofacil.model.EquipoDao;

import java.util.List;

public class EquipoServicio {

    public static final int OK = 0;
    public static final int NOMBRE_REPETIDO = 1;
    public static final int INTEGRANTES_INVALIDOS = 2;

    private final EquipoDao dao;

    public EquipoServicio(Context context) {
        dao = AppDatabase.obtener(context).equipoDao();
    }

    public int registrar(String nombre, String deporte, String nivel, int integrantes) {
        // regla 1: un equipo tiene entre 5 y 30 integrantes
        if (integrantes < 5 || integrantes > 30) {
            return INTEGRANTES_INVALIDOS;
        }
        // regla 2: no puede haber dos equipos con el mismo nombre
        if (dao.buscarPorNombre(nombre) != null) {
            return NOMBRE_REPETIDO;
        }
        dao.insertar(new Equipo(nombre, deporte, nivel, integrantes));
        return OK;
    }

    public List<Equipo> listar() {
        return dao.obtenerTodos();
    }

    public Equipo buscarPorId(int id) {
        return dao.buscarPorId(id);
    }

    public void eliminar(Equipo equipo) {
        dao.eliminar(equipo);
    }

    public int actualizar(Equipo equipo, String nombre, String deporte, String nivel, int integrantes) {
        if (integrantes < 5 || integrantes > 30) {
            return INTEGRANTES_INVALIDOS;
        }
        Equipo otro = dao.buscarPorNombre(nombre);
        if (otro != null && otro.getId() != equipo.getId()) {
            return NOMBRE_REPETIDO;
        }
        equipo.setNombre(nombre);
        equipo.setDeporte(deporte);
        equipo.setNivel(nivel);
        equipo.setIntegrantes(integrantes);
        dao.actualizar(equipo);
        return OK;
    }
}