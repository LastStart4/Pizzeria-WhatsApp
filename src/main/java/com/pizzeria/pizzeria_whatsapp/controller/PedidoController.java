package com.pizzeria.pizzeria_whatsapp.controller;

import com.pizzeria.pizzeria_whatsapp.dto.DetallePedidoRequest;
import com.pizzeria.pizzeria_whatsapp.dto.PedidoRequest;
import com.pizzeria.pizzeria_whatsapp.dto.UbicacionRequest;
import com.pizzeria.pizzeria_whatsapp.entity.Pedido;
import com.pizzeria.pizzeria_whatsapp.service.PedidoService;
import com.pizzeria.pizzeria_whatsapp.dto.EstadoPedidoRequest;
import com.pizzeria.pizzeria_whatsapp.dto.ActualizarCantidadRequest;
import com.pizzeria.pizzeria_whatsapp.dto.MontoRecibidoRequest;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pedidos")
public class PedidoController {

    private final PedidoService pedidoService;

    public PedidoController(PedidoService pedidoService) {
        this.pedidoService = pedidoService;
    }

    @GetMapping
    public List<Pedido> listarPedidos() {
        return pedidoService.listarPedidos();
    }

    @PostMapping
    public Pedido crearPedido(@RequestBody PedidoRequest request) {
        return pedidoService.crearPedido(request);
    }

    @PostMapping("/{pedidoId}/detalles")
    public Pedido agregarDetalle(
            @PathVariable Long pedidoId,
            @RequestBody DetallePedidoRequest request) {

        return pedidoService.agregarDetalle(
                pedidoId,
                request
        );
    }

    @PutMapping("/{pedidoId}/detalles/{detalleId}")
public Pedido actualizarCantidadDetalle(
        @PathVariable Long pedidoId,
        @PathVariable Long detalleId,
        @RequestBody ActualizarCantidadRequest request) {

    return pedidoService.actualizarCantidadDetalle(
            pedidoId,
            detalleId,
            request
    );
}
        @DeleteMapping("/{pedidoId}/detalles/{detalleId}")
public Pedido eliminarDetalle(
        @PathVariable Long pedidoId,
        @PathVariable Long detalleId) {

    return pedidoService.eliminarDetalle(
            pedidoId,
            detalleId
    );
}

    @PutMapping("/{pedidoId}/cliente/{clienteId}")
    public Pedido asignarCliente(
            @PathVariable Long pedidoId,
            @PathVariable Long clienteId) {

        return pedidoService.asignarCliente(
                pedidoId,
                clienteId
        );
    }

    @PutMapping("/{pedidoId}/ubicacion")
    public Pedido asignarUbicacion(
            @PathVariable Long pedidoId,
            @RequestBody UbicacionRequest request) {

        return pedidoService.asignarUbicacion(
                pedidoId,
                request
        );
    }

    @PutMapping("/{pedidoId}/estado")
public Pedido cambiarEstado(
        @PathVariable Long pedidoId,
        @RequestBody EstadoPedidoRequest request) {

    return pedidoService.cambiarEstado(
            pedidoId,
            request.getEstado()
    );
}
@PutMapping("/{pedidoId}/pago")
public Pedido registrarMontoRecibido(
        @PathVariable Long pedidoId,
        @RequestBody MontoRecibidoRequest request) {

    return pedidoService.registrarMontoRecibido(
            pedidoId,
            request
    );
}
}