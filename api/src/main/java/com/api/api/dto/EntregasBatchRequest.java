package com.api.api.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;

import java.util.List;

/**
 * DTO para manejar solicitudes batch de entregas, encapsulando una lista de EntregaRequest.
 */
public class EntregasBatchRequest {
    // Request JSON {"entregas": [...]} con @Valid
    @Valid
    @NotEmpty
    private List<EntregaRequest> entregas;

    public List<EntregaRequest> getEntregas() {
        return entregas;
    }

    public void setEntregas(List<EntregaRequest> entregas) {
        this.entregas = entregas;
    }

}
