package com.example.libreria.controller;

import com.example.libreria.model.Producto;
import com.example.libreria.service.ProductoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/productos")
public class ProductoController {

    @Autowired
    private ProductoService servicio;

    @GetMapping
    public List<Producto> listar() {
        return servicio.listarProductos();
    }

    @PostMapping
    public ResponseEntity<String> crear(@Valid @RequestBody Producto producto) {
        servicio.crearProducto(producto);
        return new ResponseEntity<>("Producto creado con éxito", HttpStatus.CREATED);
    }

    @DeleteMapping("/{nombre}")
    public ResponseEntity<String> eliminar(@PathVariable String nombre) {
        boolean fueEliminado = servicio.eliminarProducto(nombre);
       
        if (fueEliminado) {
            return new ResponseEntity<>("Producto eliminado correctamente", HttpStatus.OK);
        } else {
            return new ResponseEntity<>("Error: No se encontró el producto", HttpStatus.NOT_FOUND);
        }
    }
}