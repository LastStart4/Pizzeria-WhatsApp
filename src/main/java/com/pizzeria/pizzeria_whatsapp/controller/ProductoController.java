package com.pizzeria.pizzeria_whatsapp.controller;

import com.pizzeria.pizzeria_whatsapp.entity.Producto;
import com.pizzeria.pizzeria_whatsapp.service.ProductoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/productos")
public class ProductoController {

    private final ProductoService productoService;

    public ProductoController(ProductoService productoService) {
        this.productoService = productoService;
    }

    @GetMapping
    public List<Producto> listarProductos() {
        return productoService.listarProductos();
    }

    @GetMapping("/activos")
    public List<Producto> listarProductosActivos() {
        return productoService.listarProductosActivos();
    }

    @PostMapping
    public Producto crearProducto(@RequestBody Producto producto) {
        return productoService.crearProducto(producto);
    }
}