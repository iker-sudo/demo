package com.iesvdm.demo.controller;

import com.iesvdm.demo.modelo.Cliente;
import com.iesvdm.demo.servicio.ClienteService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class ClienteController {

    private ClienteService clienteService;

    public ClienteController(ClienteService clienteService) {
        this.clienteService = clienteService;
    }

    //ENDPOINT para la ruta http://localhostt:8080/clientes
    @GetMapping("/clientes")
    public String listarClientes(Model model) {

        List<Cliente> clienteList = clienteService.all();

        model.addAttribute("listaClientes", clienteList);

        return "clientes";
    }
}
