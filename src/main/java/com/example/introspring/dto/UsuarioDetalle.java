package com.example.introspring.dto;

import java.time.LocalDate;

public record UsuarioDetalle(
        int id,
        String nombre,
        String correo,
        String telefono,
        String rol,
        String estado,
        LocalDate fechaRegistro) {
}
