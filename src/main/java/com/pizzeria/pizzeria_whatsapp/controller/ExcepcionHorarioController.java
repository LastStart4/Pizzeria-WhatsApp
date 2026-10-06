package com.pizzeria.pizzeria_whatsapp.controller;

import com.pizzeria.pizzeria_whatsapp.entity.ExcepcionHorario;
import com.pizzeria.pizzeria_whatsapp.repository.ExcepcionHorarioRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/excepciones-horario")
public class ExcepcionHorarioController {

    private final ExcepcionHorarioRepository excepcionHorarioRepository;

    public ExcepcionHorarioController(
            ExcepcionHorarioRepository excepcionHorarioRepository) {

        this.excepcionHorarioRepository = excepcionHorarioRepository;
    }

    @GetMapping
    public List<ExcepcionHorario> listarExcepciones() {
        return excepcionHorarioRepository.findAll();
    }

    @PostMapping
    public ExcepcionHorario crearExcepcion(
            @RequestBody ExcepcionHorario excepcionHorario) {

        return excepcionHorarioRepository.save(excepcionHorario);
    }

    @DeleteMapping("/{id}")
    public void eliminarExcepcion(@PathVariable Long id) {

        excepcionHorarioRepository.deleteById(id);
    }
}