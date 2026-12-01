package com.example.introspring.controllers;

import com.example.introspring.dto.SolicitudRequest;
import com.example.introspring.dto.UsuarioToken;
import com.example.introspring.models.Solicitud;
import com.example.introspring.services.SolicitudService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/solicitudes")
public class SolicitudController {
    private final SolicitudService solicitudService;

    public SolicitudController(SolicitudService solicitudService) {
        this.solicitudService = solicitudService;
    }

    @GetMapping
    public List<Solicitud> findAll(@RequestAttribute("usuario") UsuarioToken usuario) {
        return solicitudService.findAllByUsuario(usuario.id());
    }

    @GetMapping("/{id}")
    public Solicitud findById(@PathVariable int id, @RequestAttribute("usuario") UsuarioToken usuario) {
        return solicitudService.findById(id, usuario.id());
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Solicitud create(@Valid @RequestBody SolicitudRequest request,
                            @RequestAttribute("usuario") UsuarioToken usuario) {
        return solicitudService.create(request, usuario.id());
    }

    @PutMapping("/{id}")
    public Solicitud update(@PathVariable int id, @Valid @RequestBody SolicitudRequest request,
                            @RequestAttribute("usuario") UsuarioToken usuario) {
        return solicitudService.update(id, usuario.id(), request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable int id, @RequestAttribute("usuario") UsuarioToken usuario) {
        solicitudService.delete(id, usuario.id());
    }
}
