-- TorneoFacil - esquema de la base de datos SQLite (generada por Room, version 2)
-- La app crea estas tablas sola al abrirse; este script sirve para consultarlas o recrearlas.

CREATE TABLE IF NOT EXISTS equipo (
    id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,
    nombre TEXT NOT NULL,
    deporte TEXT NOT NULL,
    nivel TEXT NOT NULL,
    integrantes INTEGER NOT NULL
);

CREATE TABLE IF NOT EXISTS partido (
    id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,
    equipoLocalId INTEGER NOT NULL,
    equipoVisitanteId INTEGER NOT NULL,
    fecha TEXT NOT NULL,
    lugar TEXT NOT NULL,
    recordatorio INTEGER NOT NULL,
    FOREIGN KEY (equipoLocalId) REFERENCES equipo(id) ON DELETE CASCADE,
    FOREIGN KEY (equipoVisitanteId) REFERENCES equipo(id) ON DELETE CASCADE
);

CREATE INDEX IF NOT EXISTS index_partido_equipoLocalId ON partido(equipoLocalId);
CREATE INDEX IF NOT EXISTS index_partido_equipoVisitanteId ON partido(equipoVisitanteId);

-- Datos de ejemplo
INSERT INTO equipo (nombre, deporte, nivel, integrantes) VALUES ('Los Halcones', 'Fútbol', 'Intermedio', 12);
INSERT INTO equipo (nombre, deporte, nivel, integrantes) VALUES ('Tigres FC', 'Fútbol', 'Avanzado', 15);
INSERT INTO partido (equipoLocalId, equipoVisitanteId, fecha, lugar, recordatorio) VALUES (1, 2, '05/12/2026 16:00', 'Estadio Municipal', 1);