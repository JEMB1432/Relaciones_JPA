package org.jemb.relaciones_jpa.Service;

import org.jemb.relaciones_jpa.DTO.Request.ProductoRequestDTO;
import org.jemb.relaciones_jpa.DTO.Response.ProductoResponseDTO;
import org.jemb.relaciones_jpa.Entity.Categoria;
import org.jemb.relaciones_jpa.Entity.Etiqueta;
import org.jemb.relaciones_jpa.Entity.Producto;
import org.jemb.relaciones_jpa.Exception.BusinessException;
import org.jemb.relaciones_jpa.Repository.CategoriaRepository;
import org.jemb.relaciones_jpa.Repository.EtiquetaRepository;
import org.jemb.relaciones_jpa.Repository.ProductoRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ProductoService {
    private ProductoRepository productoRepository;
    private CategoriaRepository categoriaRepository;
    private EtiquetaRepository etiquetaRepository;

    public ProductoService(ProductoRepository productoRepository, CategoriaRepository categoriaRepository, EtiquetaRepository etiquetaRepository) {
        this.productoRepository = productoRepository;
        this.categoriaRepository = categoriaRepository;
        this.etiquetaRepository = etiquetaRepository;
    }

    @Transactional
    public Producto crear(ProductoRequestDTO producto) {
        Categoria cat = categoriaRepository.findById(producto.categoriaId())
                .orElseThrow(() -> new RuntimeException("Categoria no encontrada"));
        Producto p = new Producto(producto.nombre(), producto.precio(), producto.stock());
        cat.addProducto(p);
        return productoRepository.save(p);
    }

    @Transactional
    public Producto asignarEtiqueta(Long productoId, Long etiquetaId) {
        Producto p = productoRepository.findById(productoId)
                .orElseThrow(() -> new BusinessException( HttpStatus.NOT_FOUND,"Producto no encontrado"));
        Etiqueta e = etiquetaRepository.findById(etiquetaId)
                .orElseThrow(() -> new BusinessException( HttpStatus.NOT_FOUND, "Etiqueta no encontrada"));
        p.getEtiquetas().add(e);
        return productoRepository.save(p);
    }

    @Transactional(readOnly = true)
    public List<ProductoResponseDTO> listar() {
        return productoRepository.findAll().stream()
                .map(p -> new ProductoResponseDTO(
                        p.getId(), p.getNombre(), p.getPrecio(), p.getStock(),
                        p.getCategoria().getNombre(),
                        p.getEtiquetas().stream().map(Etiqueta::getNombre).toList()
                )).toList();
    }
}
