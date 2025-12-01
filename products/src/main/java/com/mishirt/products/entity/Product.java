// src/main/java/com/mishirt/products/entity/Product.java
package com.mishirt.products.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "products")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // "nombre" en el front (Productos.jsx / ProductDetail.jsx)
    @NotBlank
    @Size(max = 150)
    @Column(nullable = false, length = 150)
    private String nombre;

    // "descripcion" en el front
    @Size(max = 1000)
    @Column(length = 1000)
    private String descripcion;

    // "precio" en CLP (entero)
    @NotNull
    @Min(0)
    @Column(nullable = false)
    private Integer precio;

    // "img" => URL o ruta de la imagen
    @Size(max = 255)
    private String img;

    // "equipo" (ej: Colo-Colo, Real Madrid, etc.)
    @Size(max = 120)
    private String equipo;

    // "categoria" (en tu front se usa como filtro)
    @NotBlank
    @Size(max = 80)
    @Column(nullable = false, length = 80)
    private String categoria;

    // Inventario
    @NotNull
    @Min(0)
    @Column(nullable = false)
    private Integer stock;

    // "tallas" en el front => array de strings
    @ElementCollection
    @CollectionTable(
        name = "product_tallas",
        joinColumns = @JoinColumn(name = "product_id")
    )
    @Column(name = "talla", length = 10)
    @Builder.Default
    private List<String> tallas = new ArrayList<>();

    // Para ocultar productos sin borrarlos físicamente
    @Column(nullable = false)
    @Builder.Default
    private boolean activo = true;
}
