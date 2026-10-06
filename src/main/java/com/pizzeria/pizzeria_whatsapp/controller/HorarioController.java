package com.pizzeria.pizzeria_whatsapp.controller;

import com.pizzeria.pizzeria_whatsapp.dto.ConsultaHorarioResponse;
import com.pizzeria.pizzeria_whatsapp.dto.EstadoHorarioResponse;
import com.pizzeria.pizzeria_whatsapp.entity.Horario;
import com.pizzeria.pizzeria_whatsapp.repository.HorarioRepository;
import com.pizzeria.pizzeria_whatsapp.service.HorarioService;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/horarios")
public class HorarioController {

    private final HorarioRepository horarioRepository;
    private final HorarioService horarioService;

    public HorarioController(
            HorarioRepository horarioRepository,
            HorarioService horarioService) {

        this.horarioRepository = horarioRepository;
        this.horarioService = horarioService;
    }

    @GetMapping
    public List<Horario> listarHorarios() {
        return horarioRepository.findAll();
    }

    @PostMapping
    public Horario crearHorario(@RequestBody Horario horario) {
        return horarioRepository.save(horario);
    }

    @GetMapping("/consulta")
    public ConsultaHorarioResponse consultarHorario(
            @RequestParam LocalDate fecha) {

        return horarioService.consultarHorario(fecha);
    }

    @GetMapping("/estado")
    public EstadoHorarioResponse consultarEstado() {

        return horarioService.consultarEstado();
    }
}