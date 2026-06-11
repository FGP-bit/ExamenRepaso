package cibertec.edu.controllers;

import cibertec.edu.dto.ProductoRequest;
import cibertec.edu.services.ProductoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/productos")
public class ProductoController {

    @Autowired
    private ProductoService productoService;

    // Endpoint 1 - Agregar con validación
    @PostMapping
    public ResponseEntity<?> agregar(@Valid @RequestBody ProductoRequest request) {
        return ResponseEntity.ok(productoService.agregar(request));
    }

    // Endpoint 2 - Proyección (2 atributos)
    @GetMapping("/proyeccion")
    public ResponseEntity<?> proyeccion() {
        return ResponseEntity.ok(productoService.listarProyeccion());
    }

    // Endpoint 3 - Búsqueda con Specification
    @GetMapping("/buscar")
    public ResponseEntity<?> buscar(@RequestParam(required = false) String nombre) {
        return ResponseEntity.ok(productoService.buscar(nombre));
    }
}
