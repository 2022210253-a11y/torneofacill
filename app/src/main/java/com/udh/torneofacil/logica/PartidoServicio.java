package com.udh.torneofacil.logica;

import android.content.Context;

import com.udh.torneofacil.model.AppDatabase;
import com.udh.torneofacil.model.Equipo;
import com.udh.torneofacil.model.EquipoDao;
import com.udh.torneofacil.model.Partido;
import com.udh.torneofacil.model.PartidoDao;

import java.util.ArrayList;
import java.util.List;

public class PartidoServicio {

    public static final int OK = 0;
    public static final int MISMO_EQUIPO = 1;
    public static final int EQUIPO_OCUPADO = 2;

    private final PartidoDao dao;
    private final EquipoDao equipoDao;

    public PartidoServicio(Context context) {
        dao = AppDatabase.obtener(context).partidoDao();
        equipoDao = AppDatabase.obtener(context).equipoDao();
    }

    public int programar(int localId, int visitanteId, String fecha, String lugar, boolean recordatorio) {
        // regla 1: un equipo no puede jugar contra si mismo
        if (localId == visitanteId) {
            return MISMO_EQUIPO;
        }
        // regla 2: un equipo no puede tener dos partidos en la misma fecha y hora
        if (dao.contarEnFecha(localId, fecha) > 0 || dao.contarEnFecha(visitanteId, fecha) > 0) {
            return EQUIPO_OCUPADO;
        }
        dao.insertar(new Partido(localId, visitanteId, fecha, lugar, recordatorio));
        return OK;
    }

    // cada partido como texto: "Local vs Visitante" y debajo la fecha, hora y lugar
    public List<String> listarTexto() {
        List<String> filas = new ArrayList<>();
        for (Partido p : dao.obtenerTodos()) {
            Equipo local = equipoDao.buscarPorId(p.getEquipoLocalId());
            Equipo visitante = equipoDao.buscarPorId(p.getEquipoVisitanteId());
            filas.add(local.getNombre() + " vs " + visitante.getNombre()
                    + "\n" + p.getFecha() + " · " + p.getLugar());
        }
        return filas;
    }
}