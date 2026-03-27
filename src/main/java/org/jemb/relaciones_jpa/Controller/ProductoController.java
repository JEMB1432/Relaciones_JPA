package org.jemb.relaciones_jpa.Controller;

import org.jemb.relaciones_jpa.DTO.Request.ProductoRequestDTO;
import org.jemb.relaciones_jpa.DTO.Response.ProductoResponseDTO;
import org.jemb.relaciones_jpa.Entity.Producto;
import org.jemb.relaciones_jpa.Service.ProductoService;
import org.jemb.relaciones_jpa.Util.StandardResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/productos")
public class ProductoController {
    private final ProductoService productoService;
    public ProductoController(ProductoService productoService) {
        this.productoService = productoService;
    }

    @PostMapping
    public ResponseEntity<?> crear(@RequestBody ProductoRequestDTO productoRequestDTO) {
        return StandardResponse.toStandartResponse(
                HttpStatus.CREATED,
                "Producto creado correctamente",
                productoService.crear(productoRequestDTO)
        );
    }

    @GetMapping
    public ResponseEntity<?> listar(){
        List<ProductoResponseDTO> productos = productoService.listar();
        return StandardResponse.toStandartResponse(
                HttpStatus.OK,
                "Productos obtenidos correctamente",
                productos
        );
    }

    @PostMapping("/{id}/etiquetas/{etiquetaId}")
    public ResponseEntity<?> asignarEtiqueta(@PathVariable Long id, @PathVariable Long etiquetaId) {
        Producto producto = productoService.asignarEtiqueta(id, etiquetaId);


        return StandardResponse.toStandartResponse(
                HttpStatus.CREATED,
                "Etiqueta asignada correctamente",
                toProductoResponse(producto)
        );
    }

    public ProductoResponseDTO toProductoResponse(Producto producto){
        return new ProductoResponseDTO(
                producto.getId(),
                producto.getNombre(),
                producto.getPrecio(),
                producto.getStock(),
                producto.getCategoria().getNombre(),
                producto.getEtiquetas().stream().map(e -> e.getNombre()).toList()
        );
    }
}
