CREATE TABLE solicitudes (
                             id_solicitud INTEGER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                             id_usuario INTEGER NOT NULL REFERENCES usuarios (id_usuario),
                             tipo VARCHAR(40) NOT NULL
                                 CHECK (tipo IN ('Pipa de agua', 'Revisión de medidor', 'Reparación de fuga', 'Otro')),
                             descripcion VARCHAR(500) NOT NULL,
                             fecha DATE NOT NULL DEFAULT CURRENT_DATE
);
