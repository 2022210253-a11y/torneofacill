package com.udh.torneofacil.logica;

import android.content.Context;

import com.udh.torneofacil.model.AppDatabase;
import com.udh.torneofacil.model.Partido;
import com.udh.torneofacil.model.PartidoDao;

public class PartidoServicio {

    public static final int OK = 0;
    public static final int MISMO_EQUIPO = 1;
    public static final int EQUIPO_OCUPADO = 2;

    private final PartidoDao dao;

    public PartidoServicio(Context context) {
        dao = AppDatabase.obtener(context).partidoDao();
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
}