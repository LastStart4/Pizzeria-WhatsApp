package com.pizzeria.pizzeria_whatsapp.dto;

public class DetallePedidoRequest {

    private Long presentacionId;

    private Integer cantidad;

    public DetallePedidoRequest() {
    }

    public Long getPresentacionId() {
        return presentacionId;
    }

    public void setPresentacionId(Long presentacionId) {
        this.presentacionId = presentacionId;
    }

    public Integer getCantidad() {
        return cantidad;
    }

    public void setCantidad(Integer cantidad) {
        this.cantidad = cantidad;
    }
}