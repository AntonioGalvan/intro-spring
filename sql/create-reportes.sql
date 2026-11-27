CREATE TABLE reportes (
                          id_reporte INTEGER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                          titulo VARCHAR(120) NOT NULL,
                          descripcion VARCHAR(500) NOT NULL,
                          colonia VARCHAR(80) NOT NULL,
                          estado VARCHAR(20) NOT NULL DEFAULT 'Pendiente'
                              CHECK (estado IN ('Pendiente', 'En proceso', 'Atendido')),
                          fecha DATE NOT NULL DEFAULT CURRENT_DATE
);

INSERT INTO reportes (titulo, descripcion, colonia, estado, fecha) VALUES
                                                                       ('Fuga en calle 5 de Mayo', 'Sale agua de la banqueta frente al número 120.', 'Centro', 'Pendiente', '2026-10-28'),
                                                                       ('Sin agua desde ayer', 'Toda la cuadra lleva más de 24 horas sin servicio.', 'Las Flores', 'En proceso', '2026-10-30'),
                                                                       ('Agua turbia', 'El agua sale color café en las mañanas.', 'San José', 'Atendido', '2026-11-02');