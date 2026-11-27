package com.example.introspring.services;

import com.example.introspring.dto.UsuarioDetalle;
import com.example.introspring.repositories.UsuarioRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarios;

    public UsuarioService(UsuarioRepository usuarios) {
        this.usuarios = usuarios;
    }

    public List<UsuarioDetalle> listar() {
        return usuarios.listarDetalle();
    }

    public UsuarioDetalle obtener(int id) {
        return usuarios.buscarDetalle(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "No existe el usuario con id " + id));
    }
}
