package com.juandidev.helloworld.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class helloController {

    @GetMapping("/hello/{nombre}") //enviando parámetros con @pathvariable
    public String sayHello(@PathVariable String nombre){
        return "Hello world " + nombre;
    }
    @GetMapping("/bye/{nombre}/{edad}/{profesion}")
    public String sayBye(@PathVariable String nombre,
                         @PathVariable int edad,
                         @PathVariable String profesion){
        return "Bye world " + "Nombre: "  + nombre +  " Edad: " + edad + " Profesión: " + profesion;
    }

}
