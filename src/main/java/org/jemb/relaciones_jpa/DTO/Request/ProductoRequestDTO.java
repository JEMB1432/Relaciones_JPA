package org.jemb.relaciones_jpa.DTO.Request;

public record ProductoRequestDTO(
        String nombre, Double precio, Integer stock, Long categoriaId
) {
}
