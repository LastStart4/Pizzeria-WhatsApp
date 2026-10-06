package com.pizzeria.pizzeria_whatsapp.repository;

import com.pizzeria.pizzeria_whatsapp.entity.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {
}