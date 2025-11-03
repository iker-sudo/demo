package com.iesvdm.demo;

import com.iesvdm.demo.dao.ClienteDAO;
import com.iesvdm.demo.modelo.Cliente;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@Nested
@SpringBootTest
class DemoApplicationTests {

    @Autowired
    private ClienteDAO clienteDAO;


    @Test
    void contextLoads() {
    }


    @Test
    void createClienteTest() {
        Cliente cliente = Cliente.builder().nombre("Ana")
                .apellido1("García")
                .apellido2("López")
                .ciudad("Madrid")
                .categoria(1)
                .build();

        clienteDAO.create(cliente);

        System.out.println("Cliente creado con ID: " + cliente.getId());
    }
}