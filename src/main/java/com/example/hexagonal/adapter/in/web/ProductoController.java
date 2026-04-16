package com.example.hexagonal.adapter.in.web;

import com.example.hexagonal.domain.model.Producto;
import com.example.hexagonal.domain.port.in.ActualizarStockUseCase;
import com.example.hexagonal.domain.port.in.CrearProductoUseCase;
import com.example.hexagonal.domain.port.in.ListarProductosUseCase;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/productos")
public class ProductoController {

    private final CrearProductoUseCase crearProductoUseCase;
    private final ListarProductosUseCase listarProductosUseCase;
    private final ActualizarStockUseCase actualizarStockUseCase;

    public ProductoController(
            CrearProductoUseCase crearProductoUseCase,
            ListarProductosUseCase listarProductosUseCase,
            ActualizarStockUseCase actualizarStockUseCase) {
        this.crearProductoUseCase = crearProductoUseCase;
        this.listarProductosUseCase = listarProductosUseCase;
        this.actualizarStockUseCase = actualizarStockUseCase;
    }

    @PostMapping
    public ResponseEntity<Producto> crearProducto(@RequestBody Map<String, Object> body) {
        String nombre = (String) body.get("nombre");
        String descripcion = (String) body.get("descripcion");
        java.math.BigDecimal precio = new java.math.BigDecimal(body.get("precio").toString());
        int stock = Integer.parseInt(body.get("stock").toString());

        Producto creado = crearProductoUseCase.crearProducto(nombre, descripcion, precio, stock);
        return ResponseEntity.status(HttpStatus.CREATED).body(creado);
    }

    @GetMapping
    public ResponseEntity<List<Producto>> listarProductos() {
        return ResponseEntity.ok(listarProductosUseCase.listarTodos());
    }

    @PatchMapping("/{id}/stock")
    public ResponseEntity<Producto> reducirStock(
            @PathVariable Long id,
            @RequestParam int cantidad) {
        Producto actualizado = actualizarStockUseCase.reducirStock(id, cantidad);
        return ResponseEntity.ok(actualizado);
    }
}
