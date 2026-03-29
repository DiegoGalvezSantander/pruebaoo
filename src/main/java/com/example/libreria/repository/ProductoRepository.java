package com.example.libreria.repository;

import com.example.libreria.model.Producto;
import org.springframework.stereotype.Repository;
import java.util.ArrayList;
import java.util.List;

@Repository
public class ProductoRepository {
    
    private List<Producto> productos = new ArrayList<>();

    public List<Producto> obtenerTodo() {
        return productos;
    }

    public void guardar(Producto producto) {
        productos.add(producto);
    }

    public boolean eliminarPorNombre(String nombre) {
        return productos.removeIf(p -> p.getNombre().equalsIgnoreCase(nombre));
    }
}