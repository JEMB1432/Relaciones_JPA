package org.jemb.relaciones_jpa.Controller;

import org.jemb.relaciones_jpa.DTO.Response.CategoriaResponseDTO;
import org.jemb.relaciones_jpa.Service.CategoriaService;
import org.jemb.relaciones_jpa.Util.StandardResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/categorias")
public class CategoriaController {
    private final CategoriaService categoriaService;
    public CategoriaController(CategoriaService categoriaService) {
        this.categoriaService = categoriaService;
    }

    @PostMapping
    public ResponseEntity<?> crear(@RequestBody Map<String, String> body) {
        return StandardResponse.toStandartResponse(
                HttpStatus.CREATED,
                "Categoria creada correctamente",
                categoriaService.crear(body.get("nombre"), body.get("descripcion"))
        );
    }

    @GetMapping
    public ResponseEntity<?> listar() {
        List<CategoriaResponseDTO> categorias = categoriaService.listar();
        return StandardResponse.toStandartResponse(
                HttpStatus.OK,
                "Categorias obtenidas correctamente",
                categorias
        );
    }
}