package com.iesvdm.demo.dao;

import com.iesvdm.demo.modelo.Comercial;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.PreparedStatement;
import java.util.List;
import java.util.Optional;

@Slf4j
@Repository("sqlImpl")
public class ComercialDAOImpl implements ComercialDAO {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Override
    public void create(Comercial comercial) {
        String sql = """
                INSERT INTO comercial (nombre, apellido1, apellido2, comisión)
                VALUES (                    ?,          ?,         ?,        ?)
                """;

        String ids[] = {"id"};

        KeyHolder keyHolder = new GeneratedKeyHolder();

        jdbcTemplate.update(con -> {
            PreparedStatement ps = con.prepareStatement(sql, ids);
            ps.setString(1, comercial.getNombre());
            ps.setString(2, comercial.getApellido1());
            ps.setString(3, comercial.getApellido2());
            ps.setFloat(4, comercial.getComision());
            return ps;
        }, keyHolder);
        comercial.setId(keyHolder.getKey().intValue());
    }

    @Override
    public List<Comercial> getAll() {
        List<Comercial> listComerciales = jdbcTemplate.query(
                """
                SELECT * FROM comercial
                """,
                (rs, rowNum) -> new Comercial(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getString("apellido1"),
                        rs.getString("apellido2"),
                        rs.getFloat("comisión")
                )
        );

        log.debug("Devueltos {} comerciales ", listComerciales);

        return listComerciales;
    }

    @Override
    public Optional<Comercial> find(int id) {
        try {
            Comercial comercial = jdbcTemplate.queryForObject("""
                    SELECT * FROM comercial WHERE id=?
                    """,
                    (rs, rowNum) -> Comercial.builder()
                            .id(rs.getInt("id"))
                            .nombre(rs.getString("nombre"))
                            .apellido1(rs.getString("apellido1"))
                            .apellido2(rs.getString("apellido2"))
                            .comision(rs.getFloat("comisión"))
                            .build(),
                    id
            );
            return Optional.of(comercial);
        } catch (EmptyResultDataAccessException e) {
            return Optional.empty();
        }
    }

    @Override
    public void update(Comercial comercial) {
        int rowsUpdated = jdbcTemplate.update("""
                UPDATE comercial
                SET nombre = ?,
                    apellido1 = ?,
                    apellido2 = ?,
                    comisión = ?
                WHERE id = ?
                """,
                comercial.getNombre(),
                comercial.getApellido1(),
                comercial.getApellido2(),
                comercial.getComision(),
                comercial.getId());
        log.debug("filas actualizadas {} ", rowsUpdated);
    }

    @Override
    public void delete(int id) {
        int rowsUpdated = jdbcTemplate.update("""
                DELETE FROM comercial WHERE id = ?
                """, id);
        log.debug("filas actualizadas {} ", rowsUpdated);
    }
}