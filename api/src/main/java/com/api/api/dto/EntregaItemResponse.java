package com.api.api.dto;

import java.math.BigDecimal;

/**
 * DTO para representar la respuesta de un item de entrega, incluyendo el id del residuo, la cantidad entregada y los puntos obtenidos por ese item.
 */
public class EntregaItemResponse {
    // Respuesta item: idResiduo, cantidad, puntosItem

    private String idResiduo;
    private BigDecimal cantidad;
    private BigDecimal puntosItem;

    /** Constructor para crear una respuesta de item de entrega con el id del residuo, la cantidad entregada y los puntos obtenidos. */
    public EntregaItemResponse(String idResiduo, BigDecimal cantidad, BigDecimal puntosItem) {
        this.idResiduo = idResiduo;
        this.cantidad = cantidad;
        this.puntosItem = puntosItem;
    }


    // GETTERS Y SETTERS
    public String getIdResiduo() {
        return idResiduo;
    }

    public void setIdResiduo(String idResiduo) {
        this.idResiduo = idResiduo;
    }

    public BigDecimal getCantidad() {
        return cantidad;
    }

    public void setCantidad(BigDecimal cantidad) {
        this.cantidad = cantidad;
    }

    public BigDecimal getPuntosItem() {
        return puntosItem;
    }

    public void setPuntosItem(BigDecimal puntosItem) {
        this.puntosItem = puntosItem;
    }


}
