package com.pizzeria.pizzeria_whatsapp.dto;

public class DetallePedidoRequest {

    private Long presentacionId;
    private Long segundaPresentacionId;
    private Integer cantidad;

    public DetallePedidoRequest() {
    }

    public Long getPresentacionId() {
        return presentacionId;
    }

    public void setPresentacionId(Long presentacionId) {
        this.presentacionId = presentacionId;
    }

    public Long getSegundaPresentacionId() {
        return segundaPresentacionId;
    }

    public void setSegundaPresentacionId(Long segundaPresentacionId) {
        this.segundaPresentacionId = segundaPresentacionId;
    }

    public Integer getCantidad() {
        return cantidad;
    }

    public void setCantidad(Integer cantidad) {
        this.cantidad = cantidad;
    }
}

