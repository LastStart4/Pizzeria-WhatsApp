package com.pizzeria.pizzeria_whatsapp.repository;

import com.pizzeria.pizzeria_whatsapp.entity.ExcepcionHorario;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.Optional;

public interface ExcepcionHorarioRepository extends JpaRepository<ExcepcionHorario, Long> {

    Optional<ExcepcionHorario> findByFecha(LocalDate fecha);
}