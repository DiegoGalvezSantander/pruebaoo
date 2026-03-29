package com.example.libreria.model;

// Estas importaciones son obligatorias para que funcionen las etiquetas @
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/* * Estas 3 anotaciones de Lombok crean automáticamente:
 * 1. Getters y Setters (Como getNombre)
 * 2. Constructor con todos los datos
 * 3. Constructor vacío
 */
@Data 
@AllArgsConstructor
@NoArgsConstructor
public class Producto {

    @NotBlank(message = "El nombre es obligatorio")
    private String nombre;

    @NotNull(message = "El precio es obligatorio")
    private Double precio;

    @NotBlank(message = "La categoría es obligatoria")
    private String categoria;

}
