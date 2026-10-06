package com.pizzeria.pizzeria_whatsapp.service;

import com.pizzeria.pizzeria_whatsapp.dto.MenuResponse;
import com.pizzeria.pizzeria_whatsapp.entity.Producto;
import com.pizzeria.pizzeria_whatsapp.repository.ProductoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MenuService {

    private final ProductoRepository productoRepository;

    public MenuService(ProductoRepository productoRepository) {
        this.productoRepository = productoRepository;
    }

    public List<MenuResponse> obtenerMenu() {

        return productoRepository.findAll()
                .stream()
                .filter(Producto::isActivo)
                .map(producto -> new MenuResponse(
        producto.getNombre(),
        producto.getPresentaciones()
                .stream()
                .sorted((a, b) -> {
                    int ordenA = obtenerOrdenPresentacion(a.getNombre());
                    int ordenB = obtenerOrdenPresentacion(b.getNombre());
                    return Integer.compare(ordenA, ordenB);
                })
                .map(presentacion ->
                        new MenuResponse.PresentacionResponse(
                                presentacion.getNombre(),
                                presentacion.getPrecio()
                        )
                )
                .toList()
))
                .toList();
    }
private int obtenerOrdenPresentacion(String nombre) {

    return switch (nombre.toLowerCase()) {
        case "personal" -> 1;
        case "mediana" -> 2;
        case "familiar" -> 3;
        default -> 99;
    };
}
}