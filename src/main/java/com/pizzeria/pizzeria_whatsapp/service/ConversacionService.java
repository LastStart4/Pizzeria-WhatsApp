package com.pizzeria.pizzeria_whatsapp.service;

import com.pizzeria.pizzeria_whatsapp.dto.InterpretacionMensajeResponse;
import com.pizzeria.pizzeria_whatsapp.entity.Presentacion;
import com.pizzeria.pizzeria_whatsapp.entity.Producto;
import com.pizzeria.pizzeria_whatsapp.repository.PresentacionRepository;
import com.pizzeria.pizzeria_whatsapp.repository.ProductoRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class ConversacionService {

        @Value("${openai.api-key}")
    private String openaiApiKey;

    private final PresentacionRepository presentacionRepository;
    private final ProductoRepository productoRepository;

    public ConversacionService(
            PresentacionRepository presentacionRepository,
            ProductoRepository productoRepository) {

        this.presentacionRepository = presentacionRepository;
        this.productoRepository = productoRepository;
    }

    public InterpretacionMensajeResponse interpretarMensaje(String mensaje) {

        String texto = mensaje.toLowerCase();

        Producto productoEncontrado = productoRepository
                .findAll()
                .stream()
                .filter(Producto::isActivo)
                .filter(producto ->
                        texto.contains(producto.getNombre().toLowerCase())
                )
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException(
                        "No se encontró el producto solicitado"
                ));

        String presentacion = "Familiar";

        if (texto.contains("personal")) {
            presentacion = "Personal";
        } else if (texto.contains("mediana")) {
            presentacion = "Mediana";
        } else if (texto.contains("familiar")) {
            presentacion = "Familiar";
        }

        Integer cantidad = obtenerCantidad(texto);

        String presentacionBuscada = presentacion;

        Presentacion presentacionEncontrada = presentacionRepository
                .findAll()
                .stream()
                .filter(p ->
                        p.getProducto().getId()
                                .equals(productoEncontrado.getId())
                                && p.getNombre()
                                .equalsIgnoreCase(presentacionBuscada)
                )
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException(
                        "No se encontró la presentación solicitada"
                ));

        return new InterpretacionMensajeResponse(
        "AGREGAR_PRODUCTO",
        productoEncontrado.getNombre(),
        null,
        presentacionEncontrada.getNombre(),
        cantidad,
        presentacionEncontrada.getPrecio()
);
    }

    private Integer obtenerCantidad(String texto) {

        if (texto.contains("cinco") || texto.contains("5")) {
            return 5;
        }

        if (texto.contains("cuatro") || texto.contains("4")) {
            return 4;
        }

        if (texto.contains("tres") || texto.contains("3")) {
            return 3;
        }

        if (texto.contains("dos") || texto.contains("2")) {
            return 2;
        }

        return 1;
    }
}