package com.mishirt.products.controller;

import com.mishirt.products.dto.ProductRequest;
import com.mishirt.products.dto.ProductResponse;
import com.mishirt.products.service.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    // ===== Endpoints PÚBLICOS (catálogo) =====

    // GET /products  -> lista catálogo (solo activos)
    @GetMapping
    public List<ProductResponse> getAllActive() {
        return productService.getAllActive();
    }

    // GET /products/{id}  -> detalle de un producto activo
    @GetMapping("/{id}")
    public ProductResponse getById(@PathVariable Long id) {
        return productService.getActiveById(id);
    }

    // GET /products/category/{categoria}  -> por categoría (solo activos)
    @GetMapping("/category/{categoria}")
    public List<ProductResponse> getByCategoria(@PathVariable String categoria) {
        return productService.getByCategoria(categoria);
    }

    // GET /products/search?term=texto  -> búsqueda catálogo (solo activos)
    @GetMapping("/search")
    public List<ProductResponse> search(@RequestParam("term") String term) {
        return productService.searchActive(term);
    }

    // ===== Endpoints ADMIN (inventario) =====
    // Más adelante se protegerán con ROLE_ADMIN en el gateway / security

    // GET /products/admin  -> todos los productos (activos + inactivos)
    @GetMapping("/admin")
    public List<ProductResponse> getAllAdmin() {
        return productService.getAllAdmin();
    }

    // POST /products/admin  -> crear producto
    @PostMapping("/admin")
    public ResponseEntity<ProductResponse> create(@Valid @RequestBody ProductRequest request) {
        ProductResponse saved = productService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    // PUT /products/admin/{id}  -> actualizar producto
    @PutMapping("/admin/{id}")
    public ProductResponse update(@PathVariable Long id,
                                  @Valid @RequestBody ProductRequest request) {
        return productService.update(id, request);
    }

    // DELETE /products/admin/{id}  -> “eliminar” lógico (activo = false)
    @DeleteMapping("/admin/{id}")
    public ResponseEntity<Void> deleteLogical(@PathVariable Long id) {
        productService.deleteLogical(id);
        return ResponseEntity.noContent().build();
    }

    // PATCH /products/admin/{id}/activate  -> reactivar producto
    @PatchMapping("/admin/{id}/activate")
    public ResponseEntity<ProductResponse> activate(@PathVariable Long id) {
        ProductResponse response = productService.activate(id);
        return ResponseEntity.ok(response);
    }

}
