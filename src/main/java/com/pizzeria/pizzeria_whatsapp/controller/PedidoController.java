package com.pizzeria.pizzeria_whatsapp.controller;

import com.pizzeria.pizzeria_whatsapp.dto.DetallePedidoRequest;
import com.pizzeria.pizzeria_whatsapp.entity.Cliente;
import com.pizzeria.pizzeria_whatsapp.entity.DetallePedido;
import com.pizzeria.pizzeria_whatsapp.entity.Pedido;
import com.pizzeria.pizzeria_whatsapp.entity.Presentacion;
import com.pizzeria.pizzeria_whatsapp.repository.ClienteRepository;
import com.pizzeria.pizzeria_whatsapp.repository.DetallePedidoRepository;
import com.pizzeria.pizzeria_whatsapp.repository.PedidoRepository;
import com.pizzeria.pizzeria_whatsapp.repository.PresentacionRepository;
import com.pizzeria.pizzeria_whatsapp.dto.UbicacionRequest;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pedidos")
public class PedidoController {

    private final PedidoRepository pedidoRepository;
    private final DetallePedidoRepository detallePedidoRepository;
    private final PresentacionRepository presentacionRepository;
    private final ClienteRepository clienteRepository;

    public PedidoController(
            PedidoRepository pedidoRepository,
            DetallePedidoRepository detallePedidoRepository,
            PresentacionRepository presentacionRepository,
            ClienteRepository clienteRepository) {

        this.pedidoRepository = pedidoRepository;
        this.detallePedidoRepository = detallePedidoRepository;
        this.presentacionRepository = presentacionRepository;
        this.clienteRepository = clienteRepository;
    }

    @GetMapping
    public List<Pedido> listarPedidos() {
        return pedidoRepository.findAll();
    }

    @PostMapping
    public Pedido crearPedido(@RequestBody Pedido pedido) {
        return pedidoRepository.save(pedido);
    }

    @PostMapping("/{pedidoId}/detalles")
    public Pedido agregarDetalle(
            @PathVariable Long pedidoId,
            @RequestBody DetallePedidoRequest request) {

        Pedido pedido = pedidoRepository
                .findById(pedidoId)
                .orElseThrow();

        Presentacion presentacion = presentacionRepository
                .findById(request.getPresentacionId())
                .orElseThrow();

        DetallePedido detalle = new DetallePedido(
                request.getCantidad(),
                presentacion.getPrecio(),
                pedido,
                presentacion
        );

        detallePedidoRepository.save(detalle);

        pedido.getDetalles().add(detalle);

        pedido.recalcularTotal();

        return pedidoRepository.save(pedido);
    }

    @PutMapping("/{pedidoId}/cliente/{clienteId}")
    public Pedido asignarCliente(
            @PathVariable Long pedidoId,
            @PathVariable Long clienteId) {

        Pedido pedido = pedidoRepository
                .findById(pedidoId)
                .orElseThrow();

        Cliente cliente = clienteRepository
                .findById(clienteId)
                .orElseThrow();

        pedido.setCliente(cliente);

        return pedidoRepository.save(pedido);
    }
    @PutMapping("/{pedidoId}/ubicacion")
public Pedido asignarUbicacion(
        @PathVariable Long pedidoId,
        @RequestBody UbicacionRequest request) {

    Pedido pedido = pedidoRepository
            .findById(pedidoId)
            .orElseThrow();

    if (!pedido.getTipo().equalsIgnoreCase("DELIVERY")) {
        throw new IllegalArgumentException(
                "Solo los pedidos DELIVERY pueden tener una ubicación"
        );
    }

    pedido.setLatitud(request.getLatitud());
    pedido.setLongitud(request.getLongitud());

    return pedidoRepository.save(pedido);
}
}