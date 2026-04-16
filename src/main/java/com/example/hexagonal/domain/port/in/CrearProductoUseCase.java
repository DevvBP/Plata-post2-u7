package com.example.hexagonal.domain.port.in;

import com.example.hexagonal.domain.model.Producto;
import java.math.BigDecimal;

public interface CrearProductoUseCase {

    Producto crearProducto(String nombre, String descripcion, BigDecimal precio, int stock);
}
