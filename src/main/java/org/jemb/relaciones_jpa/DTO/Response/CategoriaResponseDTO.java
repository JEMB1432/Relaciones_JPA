package org.jemb.relaciones_jpa.DTO.Response;

import org.jemb.relaciones_jpa.DTO.ProductoSimpleDTO;

import java.util.List;

public record CategoriaResponseDTO(
        Long id, String nombre, String descripcion,
        List<ProductoSimpleDTO> productos) { }
