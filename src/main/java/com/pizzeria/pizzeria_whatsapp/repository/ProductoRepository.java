
package com.pizzeria.pizzeria_whatsapp.repository;

import com.pizzeria.pizzeria_whatsapp.entity.Producto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductoRepository extends JpaRepository<Producto, Long> {
}

