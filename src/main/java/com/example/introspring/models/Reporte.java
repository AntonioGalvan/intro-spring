package com.example.introspring.models;

import java.time.LocalDate;

public record Reporte(
        int id,
        String titulo,
        String descripcion,
        String colonia,
        String estado,
        LocalDate fecha
) {
}
