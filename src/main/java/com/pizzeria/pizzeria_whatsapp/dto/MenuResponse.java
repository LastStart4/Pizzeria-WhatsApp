package com.pizzeria.pizzeria_whatsapp.dto;

import java.math.BigDecimal;
import java.util.List;

public class MenuResponse {

    private String nombre;
    private List<PresentacionResponse> presentaciones;

    public MenuResponse() {
    }

    public MenuResponse(String nombre, List<PresentacionResponse> presentaciones) {
        this.nombre = nombre;
        this.presentaciones = presentaciones;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public List<PresentacionResponse> getPresentaciones() {
        return presentaciones;
    }

    public void setPresentaciones(List<PresentacionResponse> presentaciones) {
        this.presentaciones = presentaciones;
    }

    public static class PresentacionResponse {

        private String nombre;
        private BigDecimal precio;

        public PresentacionResponse() {
        }

        public PresentacionResponse(String nombre, BigDecimal precio) {
            this.nombre = nombre;
            this.precio = precio;
        }

        public String getNombre() {
            return nombre;
        }

        public void setNombre(String nombre) {
            this.nombre = nombre;
        }

        public BigDecimal getPrecio() {
            return precio;
        }

        public void setPrecio(BigDecimal precio) {
            this.precio = precio;
        }
    }
}