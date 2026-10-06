package com.pizzeria.pizzeria_whatsapp.service;

import com.pizzeria.pizzeria_whatsapp.entity.Cliente;
import com.pizzeria.pizzeria_whatsapp.repository.ClienteRepository;
import org.springframework.stereotype.Service;

@Service
public class ClienteService {

    private final ClienteRepository clienteRepository;

    public ClienteService(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    public Cliente buscarPorTelefono(String telefono) {
        return clienteRepository.findByTelefono(telefono)
                .orElse(null);
    }

    public Cliente buscarOCrear(String nombre, String telefono) {

        Cliente clienteExistente = buscarPorTelefono(telefono);

        if (clienteExistente != null) {
            return clienteExistente;
        }

        Cliente nuevoCliente = new Cliente(nombre, telefono);

        return clienteRepository.save(nuevoCliente);
    }
}