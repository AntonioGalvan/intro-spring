package com.example.introspring.services;

import com.example.introspring.dto.SolicitudRequest;
import com.example.introspring.models.Solicitud;
import com.example.introspring.repositories.SolicitudRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class SolicitudService {
    private final SolicitudRepository solicitudRepository;

    public SolicitudService(SolicitudRepository solicitudRepository) {
        this.solicitudRepository = solicitudRepository;
    }

    public List<Solicitud> findAllByUsuario(int idUsuario) {
        return solicitudRepository.findAllByUsuario(idUsuario);
    }

    public Solicitud findById(int id, int idUsuario) {
        return solicitudRepository.findById(id, idUsuario).orElseThrow(() -> notFound(id));
    }

    public Solicitud create(SolicitudRequest request, int idUsuario) {
        return solicitudRepository.create(request, idUsuario);
    }

    public Solicitud update(int id, int idUsuario, SolicitudRequest request) {
        if (!solicitudRepository.update(id, idUsuario, request)) {
            throw notFound(id);
        }

        return findById(id, idUsuario);
    }

    public void delete(int id, int idUsuario) {
        if (!solicitudRepository.delete(id, idUsuario)) {
            throw notFound(id);
        }
    }

    private ResponseStatusException notFound(int id) {
        return new ResponseStatusException(HttpStatus.NOT_FOUND, "No existe la solicitud con el id: " + id);
    }
}
