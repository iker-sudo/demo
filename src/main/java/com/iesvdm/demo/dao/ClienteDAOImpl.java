package com.iesvdm.demo.dao;

import com.iesvdm.demo.modelo.Cliente;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

//Anotación lombok para logging (traza) de la aplicación
@Slf4j
//Un Repository es un componente y a su vez un estereotipo de Spring
//que forma parte de la 'capa de persistencia'.
@Repository
public class ClienteDAOImpl implements ClienteDAO {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Override
    public void create(Cliente cliente) {

    }

    @Override
    public List<Cliente> getAll() {
        List<Cliente> listClientes = jdbcTemplate.query(
                """
                        select * from cliente c
                        """,
                (rs, rowNum) -> new Cliente(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getString("apellido1"),
                        rs.getString("apellido2"),
                        rs.getString("ciudad"),
                        rs.getInt("categoria")
                )
        );

        log.info("Devueltos {} Registros ", listClientes.size());

        log.debug("Devueltos {} clientes ", listClientes);

        return listClientes;
    }


    @Override
    public Optional<Cliente> find(int id) {

        Cliente cliente = jdbcTemplate.queryForObject("""
                select * from cliente
                where id=?
                """,
        (rs, rowNum) -> Cliente.builder()
                .id(rs.getInt("id"))
                .nombre(rs.getString("nombre"))
                .apellido1(rs.getString("apellido1"))
                .apellido2(rs.getString("apellido2"))
                .ciudad(rs.getString("ciudad"))
                .categoria(rs.getInt("categoria"))
                .build(),
                id
        );
if (cliente != null) {
        return Optional.of(cliente);
} else {
        return Optional.empty();
}
    }

    @Override
    public void update(Cliente cliente) {

    }

    @Override
    public void delete(int id) {

    }
}



