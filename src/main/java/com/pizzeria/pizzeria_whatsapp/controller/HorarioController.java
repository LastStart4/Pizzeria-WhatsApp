package com.pizzeria.pizzeria_whatsapp.controller;

import com.pizzeria.pizzeria_whatsapp.entity.Horario;
import com.pizzeria.pizzeria_whatsapp.repository.HorarioRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/horarios")
public class HorarioController {

    private final HorarioRepository horarioRepository;

    public HorarioController(HorarioRepository horarioRepository) {
        this.horarioRepository = horarioRepository;
    }

    @GetMapping
    public List<Horario> listarHorarios() {
        return horarioRepository.findAll();
    }

    @PostMapping
    public Horario crearHorario(@RequestBody Horario horario) {
        return horarioRepository.save(horario);
    }
}