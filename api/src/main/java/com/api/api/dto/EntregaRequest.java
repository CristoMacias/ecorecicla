package com.api.api.dto;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;
import java.util.List;

/**
 * DTO para representar la solicitud de creación de una entrega, incluyendo la cabecera y los items asociados.
 */
public class EntregaRequest {
    // Cabecera de entrega: idEntrega, fechaHora, idUsuario, idCentro, canal, items

    @NotBlank
    private String idEntrega;

    @NotNull
    private LocalDateTime fechaHora;

    @NotBlank
    private String idUsuario;

    @NotBlank
    private String idCentro;

    @NotBlank
    private String canal;

    @Valid
    @NotEmpty
    private List<EntregaItemRequest> items;

    /**
     * Constructor vacío requerido para la deserialización de JSON.
     */
    public EntregaRequest() {
    }

    public String getIdEntrega() {
        return idEntrega;
    }

    public void setIdEntrega(String idEntrega) {
        this.idEntrega = idEntrega;
    }

    public LocalDateTime getFechaHora() {
        return fechaHora;
    }

    public void setFechaHora(LocalDateTime fechaHora) {
        this.fechaHora = fechaHora;
    }

    public String getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(String idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getIdCentro() {
        return idCentro;
    }

    public void setIdCentro(String idCentro) {
        this.idCentro = idCentro;
    }

    public String getCanal() {
        return canal;
    }

    public void setCanal(String canal) {
        this.canal = canal;
    }

    public List<EntregaItemRequest> getItems() {
        return items;
    }

    public void setItems(List<EntregaItemRequest> items) {
        this.items = items;
    }
}
