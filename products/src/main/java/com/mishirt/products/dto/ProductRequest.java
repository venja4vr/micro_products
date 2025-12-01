package com.mishirt.products.dto;

import jakarta.validation.constraints.*;
import lombok.*;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProductRequest {

    @NotBlank
    @Size(max = 150)
    private String nombre;

    @Size(max = 1000)
    private String descripcion;

    @NotNull
    @Min(0)
    private Integer precio;

    @Size(max = 255)
    private String img;

    @Size(max = 120)
    private String equipo;

    @NotBlank
    @Size(max = 80)
    private String categoria;

    @NotNull
    @Min(0)
    private Integer stock;

    @NotNull
    private List<@Size(max = 10) String> tallas;
}
