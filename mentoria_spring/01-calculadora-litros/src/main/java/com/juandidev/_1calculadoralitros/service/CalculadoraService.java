package com.juandidev._1calculadoralitros.service;

import org.springframework.stereotype.Service;

@Service
public class CalculadoraService implements ICalculadoraService {
    @Override
    public double convertirGalonesALitros(double galones) {
        return galones * 3.78541;
    }
}
