package com.iesvdm.demo.modelo;


import com.iesvdm.demo.dao.ClienteDAO;
import lombok.Data;

import java.io.Serializable;
import java.util.List;
import java.util.Optional;

@Data
public class Cliente implements ClienteDAO {
    private int id;
    private String nombre;
    private String apellido1;
    private String apellido2;
    private int categoria;

    @Override
    public void create(Cliente cliente) {

    }

    @Override
    public List<Cliente> getAll() {
        return List.of();
    }

    @Override
    public Optional<Cliente> find(int id) {
        return Optional.empty();
    }

    @Override
    public void update(Cliente cliente) {

    }

    @Override
    public void delete(int id) {

    }
}
