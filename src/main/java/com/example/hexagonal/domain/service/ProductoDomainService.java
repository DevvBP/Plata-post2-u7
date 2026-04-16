package com.example.hexagonal.domain.service;

import com.example.hexagonal.domain.model.Producto;
import com.example.hexagonal.domain.model.PrecioInvalidoException;
import com.example.hexagonal.domain.model.ProductoNotFoundException;
import com.example.hexagonal.domain.port.in.ActualizarStockUseCase;
import com.example.hexagonal.domain.port.in.CrearProductoUseCase;
import com.example.hexagonal.domain.port.in.ListarProductosUseCase;
import com.example.hexagonal.domain.port.out.ProductoRepositoryPort;

import java.math.BigDecimal;
import java.util.List;

public class ProductoDomainService implements CrearProductoUseCase, ListarProductosUseCase, ActualizarStockUseCase {

    private final ProductoRepositoryPort productoRepositoryPort;

    public ProductoDomainService(ProductoRepositoryPort productoRepositoryPort) {
        this.productoRepositoryPort = productoRepositoryPort;
    }

    @Override
    public Producto crearProducto(String nombre, String descripcion, BigDecimal precio, int stock) {
        if (precio == null || precio.compareTo(BigDecimal.ZERO) <= 0) {
            throw new PrecioInvalidoException("El precio debe ser mayor que cero. Valor recibido: " + precio);
        }
        Producto producto = new Producto(null, nombre, descripcion, precio, stock);
        return productoRepositoryPort.guardar(producto);
    }

    @Override
    public List<Producto> listarTodos() {
        return productoRepositoryPort.buscarTodos();
    }

    @Override
    public Producto reducirStock(Long productoId, int cantidad) {
        Producto producto = productoRepositoryPort.buscarPorId(productoId)
                .orElseThrow(() -> new ProductoNotFoundException(productoId));
        producto.reducirStock(cantidad);
        return productoRepositoryPort.guardar(producto);
    }
}
