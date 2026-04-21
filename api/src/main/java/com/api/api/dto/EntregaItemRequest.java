package com.api.api.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

/**
 * DTO para representar un item de entrega, con el id del residuo y la cantidad entregada.
 */
public class EntregaItemRequest {
    // Item de enetrega: idResiduo, cantidad
    @NotBlank
    private String idResiduo;

    @NotNull
    @Positive
    private BigDecimal cantidad;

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
}
