package com.juandidev.conversortemperatura.dto;

public record TemperaturaDTO(
        Double valorOriginal,
        String unidadOrigen,
        Double valorConvertido,
        String unidadDestino) {
}
