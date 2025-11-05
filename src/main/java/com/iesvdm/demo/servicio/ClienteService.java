package com.iesvdm.demo.servicio;

import com.iesvdm.demo.dao.ClienteDAO;
import com.iesvdm.demo.modelo.Cliente;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClienteService {
//Implementar la lógica de negocio
    private ClienteDAO clienteDAO;

    // ALT+Insert -> constructor -> atributo
    //Inyección de dependencia clienteDAO a través de constructor
    public ClienteService(ClienteDAO clienteDAO) {
        this.clienteDAO = clienteDAO;
    }

    public List<Cliente> all() {
        return clienteDAO.getAll();
    }

}
