package com.udh.torneofacil.model;

import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Index;
import androidx.room.PrimaryKey;

@Entity(tableName = "partido",
        foreignKeys = {
                @ForeignKey(entity = Equipo.class, parentColumns = "id",
                        childColumns = "equipoLocalId", onDelete = ForeignKey.CASCADE),
                @ForeignKey(entity = Equipo.class, parentColumns = "id",
                        childColumns = "equipoVisitanteId", onDelete = ForeignKey.CASCADE)
        },
        indices = {@Index("equipoLocalId"), @Index("equipoVisitanteId")})
public class Partido {

    @PrimaryKey(autoGenerate = true)
    private int id;
    private int equipoLocalId;
    private int equipoVisitanteId;
    private String fecha;
    private String lugar;
    private boolean recordatorio;

    public Partido(int equipoLocalId, int equipoVisitanteId, String fecha, String lugar, boolean recordatorio) {
        this.equipoLocalId = equipoLocalId;
        this.equipoVisitanteId = equipoVisitanteId;
        this.fecha = fecha;
        this.lugar = lugar;
        this.recordatorio = recordatorio;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getEquipoLocalId() { return equipoLocalId; }
    public int getEquipoVisitanteId() { return equipoVisitanteId; }
    public String getFecha() { return fecha; }
    public String getLugar() { return lugar; }
    public boolean isRecordatorio() { return recordatorio; }
}
