package com.pizzeria.pizzeria_whatsapp.dto;

public class MensajeRequest {

    private String telefono;
    private String mensaje;

    public MensajeRequest() {
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getMensaje() {
        return mensaje;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }
}