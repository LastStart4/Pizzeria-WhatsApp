package com.pizzeria.pizzeria_whatsapp.service;

import com.pizzeria.pizzeria_whatsapp.dto.ActualizarCantidadRequest;
import com.pizzeria.pizzeria_whatsapp.dto.DetallePedidoRequest;
import com.pizzeria.pizzeria_whatsapp.dto.UbicacionRequest;
import com.pizzeria.pizzeria_whatsapp.entity.Cliente;
import com.pizzeria.pizzeria_whatsapp.entity.DetallePedido;
import com.pizzeria.pizzeria_whatsapp.entity.Pedido;
import com.pizzeria.pizzeria_whatsapp.entity.Presentacion;
import com.pizzeria.pizzeria_whatsapp.repository.ClienteRepository;
import com.pizzeria.pizzeria_whatsapp.repository.DetallePedidoRepository;
import com.pizzeria.pizzeria_whatsapp.repository.PedidoRepository;
import com.pizzeria.pizzeria_whatsapp.dto.PedidoRequest;
import com.pizzeria.pizzeria_whatsapp.repository.PresentacionRepository;
import com.pizzeria.pizzeria_whatsapp.dto.MontoRecibidoRequest;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class PedidoService {

    private final PedidoRepository pedidoRepository;
    private final DetallePedidoRepository detallePedidoRepository;
    private final PresentacionRepository presentacionRepository;
    private final ClienteRepository clienteRepository;

    public PedidoService(
            PedidoRepository pedidoRepository,
            DetallePedidoRepository detallePedidoRepository,
            PresentacionRepository presentacionRepository,
            ClienteRepository clienteRepository) {

        this.pedidoRepository = pedidoRepository;
        this.detallePedidoRepository = detallePedidoRepository;
        this.presentacionRepository = presentacionRepository;
        this.clienteRepository = clienteRepository;
    }

    public List<Pedido> listarPedidos() {
        return pedidoRepository.findAll();
    }

    public Pedido crearPedido(PedidoRequest request) {

    if (request == null
            || request.getTipo() == null
            || request.getMetodoPago() == null) {
        throw new IllegalArgumentException(
                "tipo y metodoPago son obligatorios"
        );
    }

    if (!request.getTipo().equalsIgnoreCase("DELIVERY")
            && !request.getTipo().equalsIgnoreCase("RECOJO")
            && !request.getTipo().equalsIgnoreCase("LOCAL")) {

        throw new IllegalArgumentException(
                "El tipo de pedido debe ser DELIVERY, RECOJO o LOCAL"
        );
    }

    if (request.getClienteId() == null) {
        throw new IllegalArgumentException(
                "El clienteId es obligatorio"
        );
    }

    Cliente cliente = clienteRepository
            .findById(request.getClienteId())
            .orElseThrow(() -> new IllegalArgumentException(
                    "El cliente indicado no existe"
            ));

    if (!request.getMetodoPago().equalsIgnoreCase("YAPE")
        && !request.getMetodoPago().equalsIgnoreCase("PLIN")
        && !request.getMetodoPago().equalsIgnoreCase("EFECTIVO")
        && !request.getMetodoPago().equalsIgnoreCase("TARJETA")) {

    throw new IllegalArgumentException(
            "El método de pago debe ser YAPE, PLIN, EFECTIVO o TARJETA"
    );
}     

    Pedido pedido = new Pedido(
            request.getTipo().toUpperCase(),
            "PENDIENTE",
            java.math.BigDecimal.ZERO
    );

    pedido.setMetodoPago(request.getMetodoPago().toUpperCase());

    pedido.setMontoRecibido(request.getMontoRecibido());
    
    pedido.setCliente(cliente);

    return pedidoRepository.save(pedido);
}

    public Pedido agregarDetalle(
        Long pedidoId,
        DetallePedidoRequest request) {

    if (request.getCantidad() == null || request.getCantidad() <= 0) {
        throw new IllegalArgumentException(
                "La cantidad debe ser mayor que 0"
        );
    }

    Pedido pedido = pedidoRepository
            .findById(pedidoId)
            .orElseThrow(() -> new IllegalArgumentException(
                    "El pedido indicado no existe"
            ));

    if (!pedido.getEstado().equalsIgnoreCase("PENDIENTE")) {
        throw new IllegalArgumentException(
                "Solo se pueden modificar pedidos en estado PENDIENTE"
        );
    }

    if (request.getPresentacionId() == null) {
        throw new IllegalArgumentException(
                "El presentacionId es obligatorio"
        );
    }

    Presentacion presentacion = presentacionRepository
            .findById(request.getPresentacionId())
            .orElseThrow(() -> new IllegalArgumentException(
                    "La presentación indicada no existe"
            ));

    Presentacion segundaPresentacion = null;

    if (request.getSegundaPresentacionId() != null) {

        segundaPresentacion = presentacionRepository
                .findById(request.getSegundaPresentacionId())
                .orElseThrow(() -> new IllegalArgumentException(
                        "La segunda presentación indicada no existe"
                ));

        if (!presentacion.getNombre()
                .equalsIgnoreCase(segundaPresentacion.getNombre())) {

            throw new IllegalArgumentException(
                    "Las dos mitades deben tener el mismo tamaño"
            );
        }

        if (presentacion.getProducto().getId()
                .equals(segundaPresentacion.getProducto().getId())) {

            throw new IllegalArgumentException(
                    "Las dos mitades deben ser de variedades diferentes"
            );
        }
    }

    BigDecimal precioUnitario = presentacion.getPrecio();

    if (segundaPresentacion != null
            && segundaPresentacion.getPrecio()
            .compareTo(precioUnitario) > 0) {

        precioUnitario = segundaPresentacion.getPrecio();
    }

    DetallePedido detalle = new DetallePedido(
            request.getCantidad(),
            precioUnitario,
            pedido,
            presentacion
    );

    detalle.setSegundaPresentacion(segundaPresentacion);

    pedido.getDetalles().add(detalle);

    pedido.recalcularTotal();

    if (pedido.getMetodoPago().equalsIgnoreCase("EFECTIVO")
            && pedido.getMontoRecibido() != null) {

        if (pedido.getMontoRecibido()
                .compareTo(pedido.getTotal()) < 0) {

            throw new IllegalArgumentException(
                    "El monto recibido no alcanza para pagar el pedido"
            );
        }

        BigDecimal vuelto = pedido.getMontoRecibido()
                .subtract(pedido.getTotal());

        pedido.setVuelto(vuelto);
    }

    detallePedidoRepository.save(detalle);

    return pedidoRepository.save(pedido);
}

    public Pedido asignarCliente(
            Long pedidoId,
            Long clienteId) {

        Pedido pedido = pedidoRepository
                .findById(pedidoId)
                .orElseThrow();

        Cliente cliente = clienteRepository
                .findById(clienteId)
                .orElseThrow();

        pedido.setCliente(cliente);

        return pedidoRepository.save(pedido);
    }

    public Pedido asignarUbicacion(
        Long pedidoId,
        UbicacionRequest request) {

    Pedido pedido = pedidoRepository
            .findById(pedidoId)
            .orElseThrow(() -> new IllegalArgumentException(
                    "El pedido indicado no existe"
            ));

    if (!pedido.getTipo().equalsIgnoreCase("DELIVERY")) {
        throw new IllegalArgumentException(
                "Solo los pedidos DELIVERY pueden tener una ubicación"
        );
    }

    if (request.getLatitud() == null) {
        throw new IllegalArgumentException(
                "La latitud es obligatoria"
        );
    }

    if (request.getLongitud() == null) {
        throw new IllegalArgumentException(
                "La longitud es obligatoria"
        );
    }

    if (request.getLatitud() < -90 || request.getLatitud() > 90) {
        throw new IllegalArgumentException(
                "La latitud debe estar entre -90 y 90"
        );
    }

    if (request.getLongitud() < -180 || request.getLongitud() > 180) {
        throw new IllegalArgumentException(
                "La longitud debe estar entre -180 y 180"
        );
    }

    pedido.setLatitud(request.getLatitud());
    pedido.setLongitud(request.getLongitud());

    return pedidoRepository.save(pedido);
}
    
    public Pedido cambiarEstado(
        Long pedidoId,
        String nuevoEstado) {

    Pedido pedido = pedidoRepository
            .findById(pedidoId)
            .orElseThrow(() -> new IllegalArgumentException(
                    "El pedido indicado no existe"
            ));

    String estadoActual = pedido.getEstado().toUpperCase();
    String estadoNuevo = nuevoEstado.toUpperCase();

    if (!estadoNuevo.equals("PENDIENTE")
            && !estadoNuevo.equals("CONFIRMADO")
            && !estadoNuevo.equals("EN_PREPARACION")
            && !estadoNuevo.equals("LISTO")
            && !estadoNuevo.equals("ENTREGADO")
            && !estadoNuevo.equals("CANCELADO")) {

        throw new IllegalArgumentException(
                "El estado indicado no es válido"
        );
    }

    if (estadoActual.equals("PENDIENTE")
            && estadoNuevo.equals("CONFIRMADO")
            && pedido.getTipo().equalsIgnoreCase("DELIVERY")) {

        if (pedido.getLatitud() == null || pedido.getLongitud() == null) {
            throw new IllegalArgumentException(
                    "El pedido DELIVERY debe tener una ubicación antes de ser confirmado"
            );
        }
    }

    // Validar que el pedido tenga productos antes de confirmarlo
    if (estadoActual.equals("PENDIENTE")
            && estadoNuevo.equals("CONFIRMADO")) {

        if (pedido.getDetalles().isEmpty()) {
            throw new IllegalArgumentException(
                    "El pedido debe tener al menos un producto antes de ser confirmado"
            );
        }
    }

    if (estadoActual.equals("PENDIENTE")
        && estadoNuevo.equals("CONFIRMADO")
        && pedido.getMetodoPago().equalsIgnoreCase("EFECTIVO")) {

    if (pedido.getMontoRecibido() == null) {
        throw new IllegalArgumentException(
                "El pedido en efectivo debe tener un monto recibido antes de ser confirmado"
        );
    }

    if (pedido.getMontoRecibido().compareTo(pedido.getTotal()) < 0) {
        throw new IllegalArgumentException(
                "El monto recibido no alcanza para pagar el pedido"
        );
    }
}

    boolean transicionValida = false;

    if (estadoActual.equals("PENDIENTE")
            && (estadoNuevo.equals("CONFIRMADO")
            || estadoNuevo.equals("CANCELADO"))) {

        transicionValida = true;

    } else if (estadoActual.equals("CONFIRMADO")
            && (estadoNuevo.equals("EN_PREPARACION")
            || estadoNuevo.equals("CANCELADO"))) {

        transicionValida = true;

    } else if (estadoActual.equals("EN_PREPARACION")
            && (estadoNuevo.equals("LISTO")
            || estadoNuevo.equals("CANCELADO"))) {

        transicionValida = true;

    } else if (estadoActual.equals("LISTO")
            && estadoNuevo.equals("ENTREGADO")) {

        transicionValida = true;
    }

    if (!transicionValida) {
        throw new IllegalArgumentException(
                "No se puede cambiar el pedido de "
                        + estadoActual
                        + " a "
                        + estadoNuevo
        );
    }

    pedido.setEstado(estadoNuevo);

    return pedidoRepository.save(pedido);
}

public Pedido actualizarCantidadDetalle(
        Long pedidoId,
        Long detalleId,
        ActualizarCantidadRequest request) {

    Pedido pedido = pedidoRepository
            .findById(pedidoId)
            .orElseThrow(() -> new IllegalArgumentException(
                    "El pedido indicado no existe"
            ));

    if (!pedido.getEstado().equalsIgnoreCase("PENDIENTE")) {
        throw new IllegalArgumentException(
                "Solo se pueden modificar pedidos PENDIENTES"
        );
    }

    if (request.getCantidad() == null
            || request.getCantidad() <= 0) {

        throw new IllegalArgumentException(
                "La cantidad debe ser mayor que 0"
        );
    }

    DetallePedido detalle = pedido.getDetalles()
            .stream()
            .filter(d -> d.getId().equals(detalleId))
            .findFirst()
            .orElseThrow(() -> new IllegalArgumentException(
                    "El detalle indicado no pertenece al pedido"
            ));

    detalle.setCantidad(request.getCantidad());

    pedido.recalcularTotal();
    recalcularVueltoEfectivo(pedido);

    return pedidoRepository.save(pedido);
}

public Pedido eliminarDetalle(
        Long pedidoId,
        Long detalleId) {

    Pedido pedido = pedidoRepository
            .findById(pedidoId)
            .orElseThrow(() -> new IllegalArgumentException(
                    "El pedido indicado no existe"
            ));

    if (!pedido.getEstado().equalsIgnoreCase("PENDIENTE")) {
        throw new IllegalArgumentException(
                "Solo se pueden modificar pedidos PENDIENTES"
        );
    }

    DetallePedido detalle = pedido.getDetalles()
            .stream()
            .filter(d -> d.getId().equals(detalleId))
            .findFirst()
            .orElseThrow(() -> new IllegalArgumentException(
                    "El detalle indicado no pertenece al pedido"
            ));

    pedido.getDetalles().remove(detalle);

    pedido.recalcularTotal();
    recalcularVueltoEfectivo(pedido);

    return pedidoRepository.save(pedido);
}

public Pedido registrarMontoRecibido(
        Long pedidoId,
        MontoRecibidoRequest request) {

    Pedido pedido = pedidoRepository
            .findById(pedidoId)
            .orElseThrow(() -> new IllegalArgumentException(
                    "El pedido indicado no existe"
            ));

    if (!pedido.getEstado().equalsIgnoreCase("PENDIENTE")) {
        throw new IllegalArgumentException(
                "Solo se puede registrar el monto en pedidos PENDIENTES"
        );
    }

    if (!pedido.getMetodoPago().equalsIgnoreCase("EFECTIVO")) {
        throw new IllegalArgumentException(
                "El monto recibido solo aplica para pagos en efectivo"
        );
    }

    if (request.getMontoRecibido() == null) {
        throw new IllegalArgumentException(
                "El monto recibido es obligatorio"
        );
    }

    if (request.getMontoRecibido().compareTo(BigDecimal.ZERO) <= 0) {
        throw new IllegalArgumentException(
                "El monto recibido debe ser mayor que 0"
        );
    }

    if (pedido.getTotal().compareTo(BigDecimal.ZERO) <= 0) {
        throw new IllegalArgumentException(
                "El pedido debe tener al menos un producto"
        );
    }

    if (request.getMontoRecibido().compareTo(pedido.getTotal()) < 0) {
        throw new IllegalArgumentException(
                "El monto recibido no alcanza para pagar el pedido"
        );
    }

    pedido.setMontoRecibido(request.getMontoRecibido());

    BigDecimal vuelto = request.getMontoRecibido()
            .subtract(pedido.getTotal());

    pedido.setVuelto(vuelto);

    return pedidoRepository.save(pedido);
}

public Pedido obtenerOCrearPedidoPendiente(Cliente cliente) {

    List<Pedido> pedidosPendientes = pedidoRepository
            .findByCliente_IdAndEstadoIgnoreCaseOrderByIdDesc(
                    cliente.getId(),
                    "PENDIENTE"
            );

    if (!pedidosPendientes.isEmpty()) {
        return pedidosPendientes.get(0);
    }

    Pedido pedido = new Pedido(
            null,
            "PENDIENTE",
            BigDecimal.ZERO
    );

    pedido.setCliente(cliente);

    return pedidoRepository.save(pedido);
}

private void recalcularVueltoEfectivo(Pedido pedido) {
    if (!"EFECTIVO".equalsIgnoreCase(pedido.getMetodoPago())
            || pedido.getMontoRecibido() == null) {
        return;
    }

    if (pedido.getMontoRecibido().compareTo(pedido.getTotal()) < 0) {
        throw new IllegalArgumentException(
                "El monto recibido no alcanza para pagar el pedido"
        );
    }

    pedido.setVuelto(
            pedido.getMontoRecibido().subtract(pedido.getTotal())
    );
}

}