
package com.pizzeria.pizzeria_whatsapp.service;

import com.pizzeria.pizzeria_whatsapp.dto.DetallePedidoRequest;
import com.pizzeria.pizzeria_whatsapp.dto.InterpretacionMensajeResponse;
import com.pizzeria.pizzeria_whatsapp.entity.Cliente;
import com.pizzeria.pizzeria_whatsapp.entity.Pedido;
import com.pizzeria.pizzeria_whatsapp.entity.Presentacion;
import com.pizzeria.pizzeria_whatsapp.entity.Producto;
import com.pizzeria.pizzeria_whatsapp.repository.PedidoRepository;
import com.pizzeria.pizzeria_whatsapp.repository.PresentacionRepository;
import com.pizzeria.pizzeria_whatsapp.repository.ProductoRepository;
import org.springframework.stereotype.Service;

@Service
public class ConversacionService {

    private final PresentacionRepository presentacionRepository;
    private final ProductoRepository productoRepository;
    private final OpenAIService openAIService;
    private final ClienteService clienteService;
    private final PedidoRepository pedidoRepository;
    private final PedidoService pedidoService;

    public ConversacionService(
            PresentacionRepository presentacionRepository,
            ProductoRepository productoRepository,
            OpenAIService openAIService,
            ClienteService clienteService,
            PedidoRepository pedidoRepository,
            PedidoService pedidoService) {

        this.presentacionRepository = presentacionRepository;
        this.productoRepository = productoRepository;
        this.openAIService = openAIService;
        this.clienteService = clienteService;
        this.pedidoRepository = pedidoRepository;
        this.pedidoService = pedidoService;
    }

    public InterpretacionMensajeResponse interpretarMensaje(
            String telefono,
            String mensaje) {

        Cliente cliente = clienteService.buscarPorTelefono(telefono);

        if (cliente == null) {
            cliente = clienteService.buscarOCrear(
                    "Cliente WhatsApp",
                    telefono
            );
        }

        Pedido pedido = pedidoService.obtenerOCrearPedidoPendiente(cliente);

        InterpretacionMensajeResponse interpretacion =
                openAIService.interpretarMensaje(mensaje);

        if (!"AGREGAR_PRODUCTO".equalsIgnoreCase(
                interpretacion.getIntencion())) {
            return interpretacion;
        }

        String nombreProducto = interpretacion.getProducto();

        if (nombreProducto == null || nombreProducto.isBlank()
                || interpretacion.getPresentacion() == null
                || interpretacion.getPresentacion().isBlank()
                || interpretacion.getCantidad() == null
                || interpretacion.getCantidad() <= 0) {
            throw new IllegalArgumentException(
                    "Falta indicar producto, presentación o cantidad"
            );
        }

        if (nombreProducto.equalsIgnoreCase("pepperoni")
                || nombreProducto.equalsIgnoreCase("pizza de pepperoni")) {

            nombreProducto = "Peperoni";
        }

        Producto productoEncontrado = productoRepository
                .findByNombreIgnoreCase(nombreProducto)
                .filter(Producto::isActivo)
                .orElseThrow(() -> new IllegalArgumentException(
                        "No se encontró el producto solicitado"
                ));

        Presentacion presentacionEncontrada = presentacionRepository
                .findAll()
                .stream()
                .filter(p ->
                        p.getProducto().getId()
                                .equals(productoEncontrado.getId())
                                && p.getNombre()
                                .equalsIgnoreCase(
                                        interpretacion.getPresentacion()
                                )
                )
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException(
                        "No se encontró la presentación solicitada"
                ));

        interpretacion.setProducto(
                productoEncontrado.getNombre()
        );

        interpretacion.setPresentacion(
                presentacionEncontrada.getNombre()
        );

        interpretacion.setPrecioUnitario(
                presentacionEncontrada.getPrecio()
        );

        DetallePedidoRequest detalleRequest =
                new DetallePedidoRequest();

        detalleRequest.setPresentacionId(
                presentacionEncontrada.getId()
        );

        detalleRequest.setCantidad(
                interpretacion.getCantidad()
        );

        pedidoService.agregarDetalle(
                pedido.getId(),
                detalleRequest
        );

        return interpretacion;
    }
}
