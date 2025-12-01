package com.mishirt.products.service;

import com.mishirt.products.dto.ProductRequest;
import com.mishirt.products.dto.ProductResponse;
import com.mishirt.products.entity.Product;
import com.mishirt.products.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class ProductService {

    private final ProductRepository productRepository;

    // ===== Catálogo público =====

    @Transactional(readOnly = true)
    public List<ProductResponse> getAllActive() {
        return productRepository.findByActivoTrue()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public ProductResponse getActiveById(Long id) {
        Product product = productRepository.findByIdAndActivoTrue(id)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado o inactivo"));
        return toResponse(product);
    }

    @Transactional(readOnly = true)
    public List<ProductResponse> getByCategoria(String categoria) {
        return productRepository.findByCategoriaIgnoreCaseAndActivoTrue(categoria)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<ProductResponse> searchActive(String term) {
        return productRepository.searchActiveProducts(term)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    // ===== Administración =====

    @Transactional(readOnly = true)
    public List<ProductResponse> getAllAdmin() {
        return productRepository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public ProductResponse create(ProductRequest request) {
        Product product = toEntity(request);
        product.setId(null);     // seguridad
        product.setActivo(true); // por defecto activo
        Product saved = productRepository.save(product);
        return toResponse(saved);
    }

    public ProductResponse update(Long id, ProductRequest request) {
        Product existing = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado"));

        existing.setNombre(request.getNombre());
        existing.setDescripcion(request.getDescripcion());
        existing.setPrecio(request.getPrecio());
        existing.setImg(request.getImg());
        existing.setEquipo(request.getEquipo());
        existing.setCategoria(request.getCategoria());
        existing.setStock(request.getStock());

        existing.getTallas().clear();
        if (request.getTallas() != null) {
            existing.getTallas().addAll(new ArrayList<>(request.getTallas()));
        }

        Product updated = productRepository.save(existing);
        return toResponse(updated);
    }

    // “Eliminar” lógico (inventario / admin)
    public void deleteLogical(Long id) {
        Product existing = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado"));
        existing.setActivo(false);
        productRepository.save(existing);
    }

    // Reactivar producto
    public ProductResponse activate(Long id) {
        Product existing = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado"));

        existing.setActivo(true);
        Product saved = productRepository.save(existing);

        return toResponse(saved);
    }


    // ===== Mapeos Entity <-> DTO =====

    private ProductResponse toResponse(Product p) {
        return ProductResponse.builder()
                .id(p.getId())
                .nombre(p.getNombre())
                .descripcion(p.getDescripcion())
                .precio(p.getPrecio())
                .img(p.getImg())
                .equipo(p.getEquipo())
                .categoria(p.getCategoria())
                .stock(p.getStock())
                .tallas(p.getTallas() != null ? new ArrayList<>(p.getTallas()) : List.of())
                .activo(p.isActivo())
                .build();
    }

    private Product toEntity(ProductRequest r) {
        return Product.builder()
                .nombre(r.getNombre())
                .descripcion(r.getDescripcion())
                .precio(r.getPrecio())
                .img(r.getImg())
                .equipo(r.getEquipo())
                .categoria(r.getCategoria())
                .stock(r.getStock())
                .tallas(r.getTallas() != null ? new ArrayList<>(r.getTallas()) : new ArrayList<>())
                .build();
    }
}
