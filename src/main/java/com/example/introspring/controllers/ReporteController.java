package com.example.introspring.controllers;


import com.example.introspring.dto.ReporteRequest;
import com.example.introspring.models.Reporte;
import com.example.introspring.security.RequiereRol;
import com.example.introspring.security.Roles;
import com.example.introspring.services.ReporteService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/reportes")
public class ReporteController {
    private final ReporteService reporteService;

    public ReporteController(ReporteService reporteService) {
        this.reporteService = reporteService;
    }

    @GetMapping
    public List<Reporte> findAll() {
        return reporteService.findAll();
    }

    @GetMapping("/{id}")
    public Reporte findById(@PathVariable int id) {
        return reporteService.findById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Reporte create(@Valid @RequestBody ReporteRequest request) {
        return reporteService.create(request);
    }

    @PutMapping("/{id}")
    public Reporte update(@PathVariable int id, @Valid @RequestBody ReporteRequest request) {
        return reporteService.update(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @RequiereRol(Roles.ADMIN)
    public void delete(@PathVariable int id) {
        reporteService.delete(id);
    }
}
