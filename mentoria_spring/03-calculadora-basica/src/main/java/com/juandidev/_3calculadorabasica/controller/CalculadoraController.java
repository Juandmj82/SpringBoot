package com.juandidev._3calculadorabasica.controller;

import com.juandidev._3calculadorabasica.dto.OperacionDTO;
import com.juandidev._3calculadorabasica.service.ICalculadoraService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class CalculadoraController {

    private final ICalculadoraService calServ;

    @GetMapping("/sumar/{a}/{b}")
    public OperacionDTO sumar(@PathVariable double a, @PathVariable double b){
        double resultado = calServ.sumar(a,b);
        return new OperacionDTO("Suma: ",a , b, resultado);
    }

    @GetMapping("/restar/{a}/{b}")
    public OperacionDTO resta(@PathVariable double a, @PathVariable double b){
        double resultado = calServ.restar(a,b);
        return new OperacionDTO("Restar: ", a, b, resultado);
    }

    @GetMapping("/multiplicar/{a}/{b}")
    public  OperacionDTO multiplicar(@PathVariable double a, @PathVariable double b){
        double resultado = calServ.multiplicar(a,b);
        return new OperacionDTO("Multiplicar: ", a, b, resultado);
    }

    @GetMapping("/dividir/{a}/{b}")
    public OperacionDTO dividir(@PathVariable double a, @PathVariable double b){
        double resultado = calServ.dividir(a,b);

        String operacion = Double.isNaN(resultado)?"Error: división por cero":"División";

        return  new OperacionDTO(operacion,a , b,resultado);
    }

}
