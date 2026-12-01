package com.example.introspring.models;

import java.time.LocalDate;

public record Solicitud(
        int id,
        String tipo,
        String descripcion,
        LocalDate fecha
) {
}
