package com.pizzeria.pizzeria_whatsapp.dto;

import java.math.BigDecimal;

public class PresentacionRequest {

    private String nombre;

    private BigDecimal precio;

    private Long productoId;

    public PresentacionRequest() {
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

    public Long getProductoId() {
        return productoId;
    }

    public void setProductoId(Long productoId) {
        this.productoId = productoId;
    }
}