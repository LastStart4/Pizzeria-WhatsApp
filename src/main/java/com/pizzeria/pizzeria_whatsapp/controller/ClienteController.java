package com.pizzeria.pizzeria_whatsapp.controller;

import com.pizzeria.pizzeria_whatsapp.entity.Cliente;
import com.pizzeria.pizzeria_whatsapp.repository.ClienteRepository;
import com.pizzeria.pizzeria_whatsapp.service.ClienteService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/clientes")
public class ClienteController {

    private final ClienteRepository clienteRepository;
    private final ClienteService clienteService;

    public ClienteController(
            ClienteRepository clienteRepository,
            ClienteService clienteService) {
        this.clienteRepository = clienteRepository;
        this.clienteService = clienteService;
    }

    @GetMapping
    public List<Cliente> listarClientes() {
        return clienteRepository.findAll();
    }

    @PostMapping
    public Cliente crearCliente(@RequestBody Cliente cliente) {
        return clienteRepository.save(cliente);
    }

    @GetMapping("/telefono/{telefono}")
    public Cliente buscarPorTelefono(@PathVariable String telefono) {
        return clienteService.buscarPorTelefono(telefono);
    }

    @PostMapping("/buscar-o-crear")
    public Cliente buscarOCrear(@RequestBody Cliente cliente) {
        return clienteService.buscarOCrear(
                cliente.getNombre(),
                cliente.getTelefono()
        );
    }
}