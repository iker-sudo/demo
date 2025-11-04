package com.iesvdm.demo;

import com.iesvdm.demo.dao.ClienteDAO;
import com.iesvdm.demo.modelo.Cliente;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import javax.swing.text.html.Option;
import java.util.Optional;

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


    @Test
    void updateClienteTest() {
        Cliente cliente = Cliente.builder().nombre("Ana")
                .apellido1("García")
                .apellido2("López")
                .ciudad("Madrid")
                .categoria(1)
                .build();

        clienteDAO.create(cliente);

        cliente.setNombre("Jose");

        clienteDAO.update(cliente);

        Optional<Cliente> optionalClienteReal = clienteDAO.find(cliente.getId());

        if (optionalClienteReal.isPresent()) {
            Assertions.assertEquals("Jose", optionalClienteReal.get().getNombre());
        } else {
            Assertions.fail();
        }
    }

    @Test
    void deleteClienteTest() {
        Cliente cliente = Cliente.builder().nombre("Ana")
                .apellido1("García")
                .apellido2("López")
                .ciudad("Madrid")
                .categoria(1)
                .build();

        clienteDAO.create(cliente);

        clienteDAO.delete(cliente.getId());

        Optional<Cliente> optionalClienteReal = clienteDAO.find(cliente.getId());

        Assertions.assertTrue(optionalClienteReal.isEmpty());
    }
}