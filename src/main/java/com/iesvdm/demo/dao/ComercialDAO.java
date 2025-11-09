package com.iesvdm.demo.dao;

import com.iesvdm.demo.modelo.Cliente;
import com.iesvdm.demo.modelo.Comercial;

import java.util.List;
import java.util.Optional;

public interface ComercialDAO {
    void create(Comercial comercial);

    //Mapear operaciones CRUD a bbdd
    List<Comercial> getAll();

    Optional<Comercial> find(int id);

    public void update(Comercial comercial);

    public void delete(int id);

}
