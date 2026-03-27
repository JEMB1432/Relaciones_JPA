package org.jemb.relaciones_jpa.Service;

import org.jemb.relaciones_jpa.DTO.ProductoSimpleDTO;
import org.jemb.relaciones_jpa.DTO.Response.CategoriaResponseDTO;
import org.jemb.relaciones_jpa.Entity.Categoria;
import org.jemb.relaciones_jpa.Repository.CategoriaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CategoriaService {
    @Autowired
    private final CategoriaRepository categoriaRepository;

    public CategoriaService(CategoriaRepository categoriaRepository) {
        this.categoriaRepository = categoriaRepository;
    }

    @Transactional
    public Categoria crear(String nombre, String descripcion) {
        return categoriaRepository.save(new Categoria(nombre, descripcion));
    }

    @Transactional (readOnly = true)
    public List<CategoriaResponseDTO> listar() {
        return categoriaRepository.findAll().stream()
                .map(c -> new CategoriaResponseDTO(
                        c.getId(), c.getNombre(), c.getDescripcion(),
                        c.getProductos().stream()
                                .map(p -> new ProductoSimpleDTO(
                                        p.getId(), p.getNombre(), p.getPrecio(), p.getStock()))
                                .toList()
                )).toList();
    }
}
