package com.udh.torneofacil.model;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

@Database(entities = {Equipo.class}, version = 1, exportSchema = false)
public abstract class AppDatabase extends RoomDatabase {

    private static AppDatabase instancia;

    public abstract EquipoDao equipoDao();

    public static synchronized AppDatabase obtener(Context context) {
        if (instancia == null) {
            instancia = Room.databaseBuilder(
                            context.getApplicationContext(),
                            AppDatabase.class,
                            "torneofacil.db")
                    .allowMainThreadQueries()
                    .build();
        }
        return instancia;
    }
}