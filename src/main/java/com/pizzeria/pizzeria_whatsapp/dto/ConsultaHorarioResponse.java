package com.pizzeria.pizzeria_whatsapp.dto;

import java.time.LocalDate;
import java.time.LocalTime;

public class ConsultaHorarioResponse {

    private LocalDate fecha;
    private boolean abierto;
    private LocalTime horaApertura;
    private LocalTime horaCierre;
    private boolean esExcepcion;
    private String mensaje;

    public ConsultaHorarioResponse() {
    }

    public ConsultaHorarioResponse(
            LocalDate fecha,
            boolean abierto,
            LocalTime horaApertura,
            LocalTime horaCierre,
            boolean esExcepcion,
            String mensaje) {

        this.fecha = fecha;
        this.abierto = abierto;
        this.horaApertura = horaApertura;
        this.horaCierre = horaCierre;
        this.esExcepcion = esExcepcion;
        this.mensaje = mensaje;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public boolean isAbierto() {
        return abierto;
    }

    public void setAbierto(boolean abierto) {
        this.abierto = abierto;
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

    public boolean isEsExcepcion() {
        return esExcepcion;
    }

    public void setEsExcepcion(boolean esExcepcion) {
        this.esExcepcion = esExcepcion;
    }

    public String getMensaje() {
        return mensaje;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
}
}