package com.juandidev.conversortemperatura.controller;

import com.juandidev.conversortemperatura.dto.TemperaturaDTO;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.juandidev.conversortemperatura.service.ITemperaturaService;

import lombok.RequiredArgsConstructor;
import com.juandidev.conversortemperatura.enums.TipoTemperatura;

@RestController
@RequiredArgsConstructor
public class TemperaturaController {

    private final ITemperaturaService temperaturaService;

    @GetMapping("/convertir/{valor}/{origen}/{destino}")
    public TemperaturaDTO convertir(@PathVariable double valor,
                                    @PathVariable TipoTemperatura origen,
                                    @PathVariable TipoTemperatura destino){

        double resultado = temperaturaService.convertir(valor, origen, destino);
        return new TemperaturaDTO(
            valor,
            origen.name(),
            resultado,
            destino.name()
        );
    }
}
