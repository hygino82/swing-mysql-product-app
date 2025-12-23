package br.dev.hygino.dto;

import java.time.LocalDateTime;

public record ResponseProductDto(
        Integer id,
        String name,
        Double price,
        LocalDateTime createdAt,
        LocalDateTime updatedAt) {
    
}
