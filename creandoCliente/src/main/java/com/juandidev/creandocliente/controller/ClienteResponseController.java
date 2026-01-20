package com.juandidev.creandocliente.controller;

import com.juandidev.creandocliente.model.Cliente;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController

public class ClienteResponseController {
    @GetMapping("/cliente/traer")
    public List<Cliente> traerClientes(){
        List<Cliente> listaClientes = new ArrayList<Cliente>();

        listaClientes.add(new Cliente(1L, "Zlatan", "Ibrahimovic"));
        listaClientes.add(new Cliente(2L, "Cristiano", "Ronaldo"));
        listaClientes.add(new Cliente(3L, "Leonel", "Messi"));

        return listaClientes;
    }

    //Manipular la respuesta con ResponseEntity

    @GetMapping("/pruebaresponse")
    ResponseEntity<String> traerRespuesta(){
        return new ResponseEntity<>("Esta es una prueba de response", HttpStatus.OK);
    }


}

