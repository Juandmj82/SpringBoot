package com.juandidev._2conversormonedas.dto;

// DTO (Data Transfer Object) = "Caja de envío" para respuestas JSON
// Un 'record' es una clase inmutable (Java 14+) perfecta para DTOs
// Genera automáticamente: constructor, getters, equals, hashCode, toString

public record ResultadoDTO(
                String monedaOrigen, // Descripción de la conversión
                Double cantidad, // Valor original que envió el usuario
                Double resultado // Valor convertido

) {
        // No necesitas escribir nada aquí, el 'record' lo hace por ti
        // Para crear: new ResultadoDTO("Pesos a Dólares", 100.0, 28.0)
}
