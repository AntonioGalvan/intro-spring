package com.example.introspring.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

import java.time.LocalDate;

public record ReporteRequest (

        @NotBlank(message = "El campo titulo es obligatorio")
        String titulo,

        @NotBlank(message = "El campo descripcion es obligatorio")
        String descripcion,

        @NotBlank(message = "El campo colonia es obligatorio")
        String colonia,

        @NotBlank(message = "El campo estado es obligatorio")
        @Pattern(regexp = "Pendiente|En proceso|Atendido",
                message = "El estado debe ser Pendiente, En proceso o Atendido")
        String estado,

        @NotNull(message = "El campo fecha es obligatorio")
        LocalDate fecha
) {
}
