package com.juandidev._3calculadorabasica.dto;

public record OperacionDTO(
        String operacion,
        Double numero1,
        Double numero2,
        Double resultado
) {
}
