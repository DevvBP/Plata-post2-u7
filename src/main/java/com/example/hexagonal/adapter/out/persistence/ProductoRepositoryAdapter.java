package com.example.hexagonal.adapter.out.persistence;

import com.example.hexagonal.domain.model.Producto;
import com.example.hexagonal.domain.port.out.ProductoRepositoryPort;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
public class ProductoRepositoryAdapter implements ProductoRepositoryPort {

    private final ProductoJpaRepository productoJpaRepository;

    public ProductoRepositoryAdapter(ProductoJpaRepository productoJpaRepository) {
        this.productoJpaRepository = productoJpaRepository;
    }

    @Override
    public Producto guardar(Producto producto) {
        ProductoJpaEntity entity = toEntity(producto);
        ProductoJpaEntity savedEntity = productoJpaRepository.save(entity);
        return toDomain(savedEntity);
    }

    @Override
    public Optional<Producto> buscarPorId(Long id) {
        return productoJpaRepository.findById(id).map(this::toDomain);
    }

    @Override
    public List<Producto> buscarTodos() {
        return productoJpaRepository.findAll()
                .stream()
                .map(this::toDomain)
                .collect(Collectors.toList());
    }

    private Producto toDomain(ProductoJpaEntity entity) {
        return new Producto(
                entity.getId(),
                entity.getNombre(),
                entity.getDescripcion(),
                entity.getPrecio(),
                entity.getStock()
        );
    }

    private ProductoJpaEntity toEntity(Producto producto) {
        return new ProductoJpaEntity(
                producto.getId(),
                producto.getNombre(),
                producto.getDescripcion(),
                producto.getPrecio(),
                producto.getStock()
        );
    }
}
