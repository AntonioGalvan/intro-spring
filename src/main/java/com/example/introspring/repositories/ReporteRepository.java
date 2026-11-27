package com.example.introspring.repositories;

import com.example.introspring.dto.ReporteRequest;
import com.example.introspring.models.Reporte;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public class ReporteRepository {
    private final JdbcTemplate jdbc;

    public ReporteRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    private static final RowMapper<Reporte> MAPPER = (rs, rowNum) -> new Reporte(
            rs.getInt("id_reporte"),
            rs.getString("titulo"),
            rs.getString("descripcion"),
            rs.getString("colonia"),
            rs.getString("estado"),
            rs.getObject("fecha", LocalDate.class)
    );

    private static final String SELECT = """
            SELECT id_reporte, titulo, descripcion, colonia, estado, fecha
            FROM reportes
            """;

    public List<Reporte> findAll() {
        return jdbc.query(SELECT + " ORDER BY fecha DESC, id_reporte DESC", MAPPER);
    }

    public Optional<Reporte> findById(int id) {
        return jdbc.query(SELECT + " WHERE id_reporte = ?", MAPPER, id).stream().findFirst();
    }

    public Reporte create(ReporteRequest request) {
        String sql = """
                INSERT INTO reportes (titulo, descripcion, colonia, estado, fecha)
                VALUES (?, ?, ?, ?, ?)
                RETURNING id_reporte;
                """;

        Integer id = jdbc.queryForObject(sql, Integer.class,
                request.titulo(),
                request.descripcion(),
                request.colonia(),
                request.estado(),
                request.fecha()
        );

        return findById(id).orElseThrow();
    }

    public boolean update(int id, ReporteRequest request) {
        String sql = """
                UPDATE reportes
                SET titulo = ?, descripcion = ?, colonia = ?, estado = ?, fecha = ?
                WHERE id_reporte = ?
                """;

        return jdbc.update(sql,
                request.titulo(),
                request.descripcion(),
                request.colonia(),
                request.estado(),
                request.fecha(),
                id) > 0;
    }

    public boolean delete(int id) {
        return jdbc.update("DELETE FROM reportes WHERE id_reporte = ?", id) > 0;
    }
}
