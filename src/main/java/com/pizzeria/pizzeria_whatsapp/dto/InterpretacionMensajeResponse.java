
package com.pizzeria.pizzeria_whatsapp.dto;

import java.math.BigDecimal;

public class InterpretacionMensajeResponse {

    private String intencion;
    private String producto;
    private String segundoProducto;
    private String presentacion;
    private Integer cantidad;
    private BigDecimal precioUnitario;

    public InterpretacionMensajeResponse() {
    }

    public InterpretacionMensajeResponse(
            String intencion,
            String producto,
            String segundoProducto,
            String presentacion,
            Integer cantidad,
            BigDecimal precioUnitario) {

        this.intencion = intencion;
        this.producto = producto;
        this.segundoProducto = segundoProducto;
        this.presentacion = presentacion;
        this.cantidad = cantidad;
        this.precioUnitario = precioUnitario;
    }

    public String getIntencion() {
        return intencion;
    }

    public void setIntencion(String intencion) {
        this.intencion = intencion;
    }

    public String getProducto() {
        return producto;
    }

    public void setProducto(String producto) {
        this.producto = producto;
    }

    public String getSegundoProducto() {
        return segundoProducto;
    }

    public void setSegundoProducto(String segundoProducto) {
        this.segundoProducto = segundoProducto;
    }

    public String getPresentacion() {
        return presentacion;
    }

    public void setPresentacion(String presentacion) {
        this.presentacion = presentacion;
    }

    public Integer getCantidad() {
        return cantidad;
    }

    public void setCantidad(Integer cantidad) {
        this.cantidad = cantidad;
    }

    public BigDecimal getPrecioUnitario() {
        return precioUnitario;
    }

    public void setPrecioUnitario(BigDecimal precioUnitario) {
        this.precioUnitario = precioUnitario;
    }
}

