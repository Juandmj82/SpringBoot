package com.juandidev.helloworld.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class helloControllerRequest {

    @GetMapping("/hello") //enviando parámetros con @pathvariable
    public String sayHello(@RequestParam  String nombre){
        return "Hello world " + nombre;
    }

    @GetMapping("/bye")
    public String sayBye(
                         @RequestParam String nombre,
                         @RequestParam int edad,
                         @RequestParam String profesion){
        return "Bye world " + "Nombre: "  + nombre +  " Edad: " + edad + " Profesión: " + profesion;
    }
    
}
