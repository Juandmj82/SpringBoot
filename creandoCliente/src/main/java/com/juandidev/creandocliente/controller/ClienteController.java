package com.juandidev.creandocliente.controller;

import com.juandidev.creandocliente.model.Cliente;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ClienteController {
    @PostMapping("/cliente")
    public void crearCliente(@RequestBody Cliente cli){

        System.out.println("Cliente creado ");
        System.out.println("Nombre: " + cli.getNombre());
        System.out.println("Apellido: " + cli.getApellido());

    }
}

