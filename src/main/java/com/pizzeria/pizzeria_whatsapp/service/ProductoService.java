package com.pizzeria.pizzeria_whatsapp.service;

import com.pizzeria.pizzeria_whatsapp.entity.Producto;
import com.pizzeria.pizzeria_whatsapp.repository.ProductoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductoService {

    private final ProductoRepository productoRepository;

    public ProductoService(ProductoRepository productoRepository) {
        this.productoRepository = productoRepository;
    }

    public List<Producto> listarProductos() {
        return productoRepository.findAll();
    }

    public List<Producto> listarProductosActivos() {
        return productoRepository.findAll()
                .stream()
                .filter(Producto::isActivo)
                .toList();
    }

    public Producto crearProducto(Producto producto) {
        return productoRepository.save(producto);
    }
}