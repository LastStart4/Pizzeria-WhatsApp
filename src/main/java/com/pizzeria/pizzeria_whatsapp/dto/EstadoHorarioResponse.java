package com.pizzeria.pizzeria_whatsapp.dto;

import java.time.LocalDate;
import java.time.LocalTime;

public class EstadoHorarioResponse {

    private boolean abierto;
    private LocalDate fecha;
    private LocalTime horaActual;
    private LocalTime horaApertura;
    private LocalTime horaCierre;

    public EstadoHorarioResponse() {
    }

    public EstadoHorarioResponse(
            boolean abierto,
            LocalDate fecha,
            LocalTime horaActual,
            LocalTime horaApertura,
            LocalTime horaCierre) {

        this.abierto = abierto;
        this.fecha = fecha;
        this.horaActual = horaActual;
        this.horaApertura = horaApertura;
        this.horaCierre = horaCierre;
    }

    public boolean isAbierto() {
        return abierto;
    }

    public void setAbierto(boolean abierto) {
        this.abierto = abierto;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public LocalTime getHoraActual() {
        return horaActual;
    }

    public void setHoraActual(LocalTime horaActual) {
        this.horaActual = horaActual;
    }

    public LocalTime getHoraApertura() {
        return horaApertura;
    }

    public void setHoraApertura(LocalTime horaApertura) {
        this.horaApertura = horaApertura;
    }

    public LocalTime getHoraCierre() {
        return horaCierre;
    }

    public void setHoraCierre(LocalTime horaCierre) {
        this.horaCierre = horaCierre;
    }
}