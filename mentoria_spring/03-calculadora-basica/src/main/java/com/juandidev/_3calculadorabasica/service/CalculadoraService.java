package com.juandidev._3calculadorabasica.service;

import org.springframework.stereotype.Service;

@Service
public class CalculadoraService implements ICalculadoraService {
    @Override
    public double sumar(double numero1, double numero2) {
        return numero1 + numero2;
    }

    @Override
    public double restar(double numero1, double numero2) {
        return numero1 - numero2;
    }

    @Override
    public double multiplicar(double numero1, double numero2) {
        return numero1 * numero2;
    }

    @Override
    public double dividir(double numero1, double numero2) {

        if(numero2 == 0){
            return Double.NaN;
        }
        return numero1 / numero2;
    }
}
