package com.example.introspring.controllers;

import com.example.introspring.dto.UsuarioDetalle;
import com.example.introspring.security.RequiereRol;
import com.example.introspring.security.Roles;
import com.example.introspring.services.UsuarioService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {

    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @GetMapping
    @RequiereRol(Roles.ADMIN)
    public List<UsuarioDetalle> listar() {

        return usuarioService.listar();
    }

    @GetMapping("/{id}")
    @RequiereRol(Roles.ADMIN)
    public UsuarioDetalle obtener(@PathVariable int id) {

        return usuarioService.obtener(id);
    }
}
