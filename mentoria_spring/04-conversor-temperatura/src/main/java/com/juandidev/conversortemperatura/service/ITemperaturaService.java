package com.juandidev.conversortemperatura.service;

import com.juandidev.conversortemperatura.enums.TipoTemperatura;

public interface ITemperaturaService {
    double convertir(double valor, TipoTemperatura origen, TipoTemperatura destino);

}
