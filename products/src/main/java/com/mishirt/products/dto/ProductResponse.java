package com.mishirt.products.dto;

import lombok.*;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProductResponse {

    private Long id;
    private String nombre;
    private String descripcion;
    private Integer precio;
    private String img;
    private String equipo;
    private String categoria;
    private Integer stock;
    private List<String> tallas;
    private boolean activo;
}
