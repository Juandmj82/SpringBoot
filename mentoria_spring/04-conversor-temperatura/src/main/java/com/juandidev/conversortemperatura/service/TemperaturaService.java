package com.juandidev.conversortemperatura.service;

import org.springframework.stereotype.Service;

import com.juandidev.conversortemperatura.enums.TipoTemperatura;

@Service
public class TemperaturaService implements ITemperaturaService {

    @Override
    public double convertir(double valor, TipoTemperatura origen, TipoTemperatura destino) {
        
        if(origen.equals(destino)) {
            return  valor;
        }
        
        switch(origen) {
            case CELSIUS:
                if(destino.equals(TipoTemperatura.FAHRENHEIT)) {
                    return valor * 9.0/5.0 + 32;
                }else if(destino.equals(TipoTemperatura.KELVIN)) {
                    return valor + 273.15;
                }
                break;
            case FAHRENHEIT:
                if(destino.equals(TipoTemperatura.CELSIUS)) {
                    return (valor - 32) * 5.0/9.0;
                }else if(destino.equals(TipoTemperatura.KELVIN)) {
                    return (valor - 32) * 5.0/9.0 + 273.15;
                }
                break;
            case KELVIN:
                if(destino.equals(TipoTemperatura.CELSIUS)) {
                    return valor - 273.15;
                }else if(destino.equals(TipoTemperatura.FAHRENHEIT)) {
                    return (valor - 273.15) * 9.0/5.0 + 32;
                }
                break;
        }
        return 0.0;
    }


}

