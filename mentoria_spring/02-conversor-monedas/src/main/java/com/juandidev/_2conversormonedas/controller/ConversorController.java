package com.juandidev._2conversormonedas.controller;

import com.juandidev._2conversormonedas.dto.ResultadoDTO;
import com.juandidev._2conversormonedas.service.IConversorService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController // 1. Marca esta clase como controlador REST
@RequiredArgsConstructor // 2. Lombok genera constructor para inyección
public class ConversorController {

    // 3. Inyección por constructor (gracias a @RequiredArgsConstructor)
    private final IConversorService conService;

    // PATRÓN DE MÉTODO CON DTO - Memoriza estos 4 pasos:

    @GetMapping("/dolares-pesos/{dolar}") // PASO 1: Define la ruta única
    public ResultadoDTO dolaresAPesos(@PathVariable double dolar) { // PASO 2: Retorna DTO, recibe PathVariable
        // PASO 3: Llama al servicio para obtener el cálculo
        double resultado = conService.dolaresAPesos(dolar);

        // PASO 4: Crea y retorna el DTO (new NombreDTO(datos...))
        return new ResultadoDTO("Dólar a peso", dolar, resultado);
    }

    @GetMapping("/dolares-euros/{dolares}")
    public ResultadoDTO dolaresAEuros(@PathVariable double dolares) {
        double resultado = conService.dolaresAEuros(dolares);
        return new ResultadoDTO("Dólares a euros", dolares, resultado);
    }

    @GetMapping("/euros-pesos/{euros}")
    public ResultadoDTO eurosAPesos(@PathVariable double euros) {
        double resultado = conService.eurosAPesos(euros);
        return new ResultadoDTO("Euros a pesos", euros, resultado);
    }

}
