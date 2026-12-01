package com.example.introspring.repositories;

import com.example.introspring.dto.SolicitudRequest;
import com.example.introspring.models.Solicitud;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public class SolicitudRepository {
    private final JdbcTemplate jdbc;

    public SolicitudRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    private static final RowMapper<Solicitud> MAPPER = (rs, rowNum) -> new Solicitud(
            rs.getInt("id_solicitud"),
            rs.getString("tipo"),
            rs.getString("descripcion"),
            rs.getObject("fecha", LocalDate.class)
    );

    private static final String SELECT = """
            SELECT id_solicitud, tipo, descripcion, fecha
            FROM solicitudes
            """;

    public List<Solicitud> findAllByUsuario(int idUsuario) {
        return jdbc.query(SELECT + " WHERE id_usuario = ? ORDER BY fecha DESC, id_solicitud DESC", MAPPER, idUsuario);
    }

    public Optional<Solicitud> findById(int id, int idUsuario) {
        return jdbc.query(SELECT + " WHERE id_solicitud = ? AND id_usuario = ?", MAPPER, id, idUsuario)
                .stream().findFirst();
    }

    public Solicitud create(SolicitudRequest request, int idUsuario) {
        String sql = """
                INSERT INTO solicitudes (id_usuario, tipo, descripcion)
                VALUES (?, ?, ?)
                RETURNING id_solicitud;
                """;

        Integer id = jdbc.queryForObject(sql, Integer.class,
                idUsuario,
                request.tipo(),
                request.descripcion()
        );

        return findById(id, idUsuario).orElseThrow();
    }

    public boolean update(int id, int idUsuario, SolicitudRequest request) {
        String sql = """
                UPDATE solicitudes
                SET tipo = ?, descripcion = ?
                WHERE id_solicitud = ? AND id_usuario = ?
                """;

        return jdbc.update(sql,
                request.tipo(),
                request.descripcion(),
                id,
                idUsuario) > 0;
    }

    public boolean delete(int id, int idUsuario) {
        return jdbc.update("DELETE FROM solicitudes WHERE id_solicitud = ? AND id_usuario = ?", id, idUsuario) > 0;
    }
}
