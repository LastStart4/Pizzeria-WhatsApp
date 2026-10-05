package com.pizzeria.pizzeria_whatsapp.controller;

import com.pizzeria.pizzeria_whatsapp.entity.Presentacion;
import com.pizzeria.pizzeria_whatsapp.entity.Producto;
import com.pizzeria.pizzeria_whatsapp.repository.PresentacionRepository;
import com.pizzeria.pizzeria_whatsapp.repository.ProductoRepository;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.util.Map;

@RestController
@RequestMapping("/api/menu")
public class MenuController {

    private final ProductoRepository productoRepository;
    private final PresentacionRepository presentacionRepository;

    public MenuController(
            ProductoRepository productoRepository,
            PresentacionRepository presentacionRepository) {

        this.productoRepository = productoRepository;
        this.presentacionRepository = presentacionRepository;
    }

    @PostMapping("/cargar")
    public String cargarMenu() {

        cargarPizza("La Granjera", 28, 34, 45);
        cargarPizza("La Diabla", 26, 31, 40);
        cargarPizza("Al Olivo", 30, 35, 42);
        cargarPizza("La Julita", 32, 40, 50);
        cargarPizza("Carnívora", 35, 45, 55);
        cargarPizza("Lomo Saltado", 35, 45, 55);
        cargarPizza("Parrillera", 35, 45, 55);
        cargarPizza("Amazónica", 40, 50, 60);
        cargarPizza("Hornito", 30, 35, 45);
        cargarPizza("Hawaiana", 28, 34, 45);
        cargarPizza("Tropical", 30, 35, 48);
        cargarPizza("Super Hornito", 32, 38, 48);
        cargarPizza("4 Estaciones", 32, 40, 48);
        cargarPizza("Pollo BBQ", 40, 50, 60);
        cargarPizza("Americana", 26, 31, 40);
        cargarPizza("Peperoni", 26, 31, 40);
        cargarPizza("Vegetariana", 27, 32, 45);
        cargarPizza("Continental", 28, 33, 43);

        return "Menú cargado correctamente";
    }

    private void cargarPizza(
            String nombre,
            double precioPersonal,
            double precioMediana,
            double precioFamiliar) {

        Producto producto = productoRepository
                .findAll()
                .stream()
                .filter(p -> p.getNombre().equalsIgnoreCase(nombre))
                .findFirst()
                .orElseGet(() -> {
                    Producto nuevo = new Producto(nombre, "PIZZA", true);
                    return productoRepository.save(nuevo);
                });

        agregarPresentacion(producto, "Personal", precioPersonal);
        agregarPresentacion(producto, "Mediana", precioMediana);
        agregarPresentacion(producto, "Familiar", precioFamiliar);
    }

    private void agregarPresentacion(
            Producto producto,
            String nombre,
            double precio) {

        boolean existe = presentacionRepository.findAll()
                .stream()
                .anyMatch(p ->
                        p.getProducto().getId().equals(producto.getId())
                                && p.getNombre().equalsIgnoreCase(nombre));

        if (!existe) {
            Presentacion presentacion = new Presentacion(
                    nombre,
                    BigDecimal.valueOf(precio),
                    producto
            );

            presentacionRepository.save(presentacion);
        }
    }
}