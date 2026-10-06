package com.pizzeria.pizzeria_whatsapp.service;

import com.pizzeria.pizzeria_whatsapp.dto.ConsultaHorarioResponse;
import com.pizzeria.pizzeria_whatsapp.dto.EstadoHorarioResponse;
import com.pizzeria.pizzeria_whatsapp.entity.ExcepcionHorario;
import com.pizzeria.pizzeria_whatsapp.entity.Horario;
import com.pizzeria.pizzeria_whatsapp.repository.ExcepcionHorarioRepository;
import com.pizzeria.pizzeria_whatsapp.repository.HorarioRepository;
import org.springframework.stereotype.Service;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalTime;

@Service
public class HorarioService {

    private final HorarioRepository horarioRepository;
    private final ExcepcionHorarioRepository excepcionHorarioRepository;

    public HorarioService(
            HorarioRepository horarioRepository,
            ExcepcionHorarioRepository excepcionHorarioRepository) {

        this.horarioRepository = horarioRepository;
        this.excepcionHorarioRepository = excepcionHorarioRepository;
    }

    public ConsultaHorarioResponse consultarHorario(LocalDate fecha) {

        var excepcion = excepcionHorarioRepository.findByFecha(fecha);

        if (excepcion.isPresent()) {

            ExcepcionHorario horarioExcepcion = excepcion.get();

            String mensaje;

            if (horarioExcepcion.isAbierto()) {
                mensaje = "El "
                        + obtenerNombreDiaVisible(fecha)
                        + " "
                        + fecha.getDayOfMonth()
                        + " de "
                        + obtenerNombreMes(fecha)
                        + " atendemos de "
                        + horarioExcepcion.getHoraApertura()
                        + " a "
                        + horarioExcepcion.getHoraCierre()
                        + ".";
            } else {
                mensaje = "El "
                        + obtenerNombreDiaVisible(fecha)
                        + " "
                        + fecha.getDayOfMonth()
                        + " de "
                        + obtenerNombreMes(fecha)
                        + " no atendemos.";
            }

            return new ConsultaHorarioResponse(
                    fecha,
                    horarioExcepcion.isAbierto(),
                    horarioExcepcion.getHoraApertura(),
                    horarioExcepcion.getHoraCierre(),
                    true,
                    mensaje
            );
        }

        String dia = obtenerNombreDia(fecha);

        Horario horario = horarioRepository
                .findByDia(dia)
                .orElseThrow();

        String mensaje;

        if (horario.isAbierto()) {
            mensaje = "El "
                    + obtenerNombreDiaVisible(fecha)
                    + " "
                    + fecha.getDayOfMonth()
                    + " de "
                    + obtenerNombreMes(fecha)
                    + " atendemos de "
                    + horario.getHoraApertura()
                    + " a "
                    + horario.getHoraCierre()
                    + ".";
        } else {
            mensaje = "El "
                    + obtenerNombreDiaVisible(fecha)
                    + " "
                    + fecha.getDayOfMonth()
                    + " de "
                    + obtenerNombreMes(fecha)
                    + " no atendemos.";
        }

        return new ConsultaHorarioResponse(
                fecha,
                horario.isAbierto(),
                horario.getHoraApertura(),
                horario.getHoraCierre(),
                false,
                mensaje
        );
    }

    public EstadoHorarioResponse consultarEstado() {

        LocalDate fecha = LocalDate.now();
        LocalTime horaActual = LocalTime.now();

        ConsultaHorarioResponse horarioDelDia =
                consultarHorario(fecha);

        if (!horarioDelDia.isAbierto()) {

            return new EstadoHorarioResponse(
                    false,
                    fecha,
                    horaActual,
                    null,
                    null
            );
        }

        boolean abierto =
                !horaActual.isBefore(horarioDelDia.getHoraApertura())
                && !horaActual.isAfter(horarioDelDia.getHoraCierre());

        return new EstadoHorarioResponse(
                abierto,
                fecha,
                horaActual,
                horarioDelDia.getHoraApertura(),
                horarioDelDia.getHoraCierre()
        );
    }

    private String obtenerNombreDia(LocalDate fecha) {

        DayOfWeek diaSemana = fecha.getDayOfWeek();

        return switch (diaSemana) {
            case MONDAY -> "LUNES";
            case TUESDAY -> "MARTES";
            case WEDNESDAY -> "MIERCOLES";
            case THURSDAY -> "JUEVES";
            case FRIDAY -> "VIERNES";
            case SATURDAY -> "SABADO";
            case SUNDAY -> "DOMINGO";
        };
    }

    private String obtenerNombreDiaVisible(LocalDate fecha) {

        DayOfWeek diaSemana = fecha.getDayOfWeek();

        return switch (diaSemana) {
            case MONDAY -> "lunes";
            case TUESDAY -> "martes";
            case WEDNESDAY -> "miércoles";
            case THURSDAY -> "jueves";
            case FRIDAY -> "viernes";
            case SATURDAY -> "sábado";
            case SUNDAY -> "domingo";
        };
    }

    private String obtenerNombreMes(LocalDate fecha) {

        return switch (fecha.getMonthValue()) {
            case 1 -> "enero";
            case 2 -> "febrero";
            case 3 -> "marzo";
            case 4 -> "abril";
            case 5 -> "mayo";
            case 6 -> "junio";
            case 7 -> "julio";
            case 8 -> "agosto";
            case 9 -> "septiembre";
            case 10 -> "octubre";
            case 11 -> "noviembre";
            case 12 -> "diciembre";
            default -> "";
        };
    }
}