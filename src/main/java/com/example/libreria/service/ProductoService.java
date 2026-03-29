package com.example.libreria.service;

import com.example.libreria.model.Producto;
import com.example.libreria.repository.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ProductoService {

    @Autowired
    private ProductoRepository repositorio;

    public List<Producto> listarProductos() {
        return repositorio.obtenerTodo();
    }

    public void crearProducto(Producto producto) {
        repositorio.guardar(producto);
    }

    public boolean eliminarProducto(String nombre) {
        return repositorio.eliminarPorNombre(nombre);
    }
}