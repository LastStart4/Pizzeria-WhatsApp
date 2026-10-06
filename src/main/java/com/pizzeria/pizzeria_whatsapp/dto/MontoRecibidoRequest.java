package com.pizzeria.pizzeria_whatsapp.dto;

import java.math.BigDecimal;

public class MontoRecibidoRequest {

    private BigDecimal montoRecibido;

    public MontoRecibidoRequest() {
    }

    public BigDecimal getMontoRecibido() {
        return montoRecibido;
    }

    public void setMontoRecibido(BigDecimal montoRecibido) {
        this.montoRecibido = montoRecibido;
    }
}