package com.example.introspring.services;

import com.example.introspring.dto.ReporteRequest;
import com.example.introspring.models.Reporte;
import com.example.introspring.repositories.ReporteRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class ReporteService {
    private final ReporteRepository reporteRepository;

    public ReporteService(ReporteRepository reporteRepository) {
        this.reporteRepository = reporteRepository;
    }

    public List<Reporte> findAll() {
        return reporteRepository.findAll();
    }

    public Reporte findById(int id) {
        return reporteRepository.findById(id).orElseThrow(() -> notFound(id));
    }

    public Reporte create(ReporteRequest request) {
        return reporteRepository.create(request);
    }

    public Reporte update(int id, ReporteRequest request) {
        if (!reporteRepository.update(id, request)) {
            throw notFound(id);
        }

        return findById(id);
    }

    public void delete(int id) {
        if (!reporteRepository.delete(id)) {
            throw notFound(id);
        }
    }

    private ResponseStatusException notFound(int id) {
        return new ResponseStatusException(HttpStatus.NOT_FOUND, "No existe el reporte con el id: " + id);
    }
}
