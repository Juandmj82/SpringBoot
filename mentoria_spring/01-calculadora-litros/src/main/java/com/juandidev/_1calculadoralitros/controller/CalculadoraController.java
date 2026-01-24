package com.juandidev._1calculadoralitros.controller;

import com.juandidev._1calculadoralitros.service.ICalculadoraService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class CalculadoraController {

    private final ICalculadoraService calServ;

    @GetMapping("/convertidor/{galones}")
    public double convertir(@PathVariable double galones){
        return calServ.convertirGalonesALitros(galones);

    }



}
