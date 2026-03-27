package org.jemb.relaciones_jpa.DTO.Response;

import java.util.List;

public record ProductoResponseDTO(
        Long id, String nombre, Double precio, Integer stock,
        String categoriaNombre, List<String> etiquetas
) { }
