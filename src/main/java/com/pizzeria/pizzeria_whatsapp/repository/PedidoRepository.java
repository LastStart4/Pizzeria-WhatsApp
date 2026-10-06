package com.pizzeria.pizzeria_whatsapp.repository;

import com.pizzeria.pizzeria_whatsapp.entity.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PedidoRepository extends JpaRepository<Pedido, Long> {
}