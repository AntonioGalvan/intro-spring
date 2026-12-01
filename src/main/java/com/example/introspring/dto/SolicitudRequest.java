package com.example.introspring.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public record SolicitudRequest(

        @NotBlank(message = "El campo tipo es obligatorio")
        @Pattern(regexp = "Pipa de agua|Revisión de medidor|Reparación de fuga|Otro",
                message = "El tipo debe ser Pipa de agua, Revisión de medidor, Reparación de fuga u Otro")
        String tipo,

        @NotBlank(message = "El campo descripcion es obligatorio")
        String descripcion
) {
}
