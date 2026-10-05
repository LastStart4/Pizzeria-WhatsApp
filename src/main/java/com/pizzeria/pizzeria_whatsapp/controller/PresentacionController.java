package com.pizzeria.pizzeria_whatsapp.controller;

import com.pizzeria.pizzeria_whatsapp.dto.PresentacionRequest;
import com.pizzeria.pizzeria_whatsapp.entity.Presentacion;
import com.pizzeria.pizzeria_whatsapp.entity.Producto;
import com.pizzeria.pizzeria_whatsapp.repository.PresentacionRepository;
import com.pizzeria.pizzeria_whatsapp.repository.ProductoRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/presentaciones")
public class PresentacionController {

    private final PresentacionRepository presentacionRepository;
    private final ProductoRepository productoRepository;

    public PresentacionController(
            PresentacionRepository presentacionRepository,
            ProductoRepository productoRepository) {

        this.presentacionRepository = presentacionRepository;
        this.productoRepository = productoRepository;
    }

    @GetMapping
    public List<Presentacion> listarPresentaciones() {
        return presentacionRepository.findAll();
    }

    @PostMapping
    public Presentacion crearPresentacion(
            @RequestBody PresentacionRequest request) {

        Producto producto = productoRepository
                .findById(request.getProductoId())
                .orElseThrow();

        Presentacion presentacion = new Presentacion(
                request.getNombre(),
                request.getPrecio(),
                producto
        );

        return presentacionRepository.save(presentacion);
    }
}