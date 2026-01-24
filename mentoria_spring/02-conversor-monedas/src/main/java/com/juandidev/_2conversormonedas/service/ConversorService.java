package com.juandidev._2conversormonedas.service;

import org.springframework.stereotype.Service;

@Service // Esta anotación registra la clase como un Bean de Spring
public class ConversorService implements IConversorService {

    // PATRÓN DE MÉTODO DE SERVICIO:
    // 1. @Override (porque implementa la interfaz)
    // 2. Tipo de retorno (double, String, DTO, etc.)
    // 3. Nombre descriptivo del método
    // 4. Parámetros que necesita
    // 5. return con la lógica de negocio

    @Override
    public double dolaresAPesos(double dolares) {
        // La lógica de negocio va aquí (cálculos, validaciones, etc.)
        return dolares * 3.572;
    }

    @Override
    public double dolaresAEuros(double dolares) {
        return dolares * 0.85;
    }

    @Override
    public double eurosAPesos(double euros) {
        return euros * 4.229;
    }
}
