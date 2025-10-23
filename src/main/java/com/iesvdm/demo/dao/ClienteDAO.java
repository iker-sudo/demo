package com.iesvdm.demo.dao;

import com.iesvdm.demo.modelo.Cliente;

import java.util.List;
import java.util.Optional;

public interface ClienteDAO {
    void create(Cliente cliente);

    //Mapear operaciones CRUD a bbdd
    List<Cliente> getAll();

    Optional<Cliente> find(int id);

    public void update(Cliente cliente);

    public void delete(int id);

}
