// src/main/java/com/mishirt/products/repository/ProductRepository.java
package com.mishirt.products.repository;

import com.mishirt.products.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface ProductRepository extends JpaRepository<Product, Long> {

    // Catálogo público: solo productos activos
    List<Product> findByActivoTrue();

    // Detalle de producto público
    Optional<Product> findByIdAndActivoTrue(Long id);

    // Filtrar por categoría (solo activos)
    List<Product> findByCategoriaIgnoreCaseAndActivoTrue(String categoria);

    // Búsqueda por texto (nombre, descripción, equipo o categoría) solo activos
    @Query("""
           SELECT p
           FROM Product p
           WHERE p.activo = true
             AND (
                 LOWER(p.nombre)     LIKE LOWER(CONCAT('%', :term, '%')) OR
                 LOWER(p.descripcion) LIKE LOWER(CONCAT('%', :term, '%')) OR
                 LOWER(p.equipo)     LIKE LOWER(CONCAT('%', :term, '%')) OR
                 LOWER(p.categoria)  LIKE LOWER(CONCAT('%', :term, '%'))
             )
           """)
    List<Product> searchActiveProducts(@Param("term") String term);
}
