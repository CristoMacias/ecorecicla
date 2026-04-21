package com.api.api.dto;

import com.api.api.entity.CanalEntrega;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * DTO para representar la respuesta de una entrega, incluyendo su cabecera, lista de items y puntos totales.
 */
public class EntregaResponse {
    // Respuesta GET entrega: cabecera + lista de item + puntosTotal

    private String idEntrega;
    private LocalDateTime fechaHora;
    private String idUsuario;
    private String idCentro;
    private CanalEntrega canal;
    private BigDecimal puntosTotal;
    private List<EntregaItemResponse> items;

    /** Constructor para crear una instancia de EntregaResponse con todos los campos necesarios.
     * @param idEntrega El ID de la entrega.
     * @param fechaHora La fecha y hora de la entrega.
     * @param idUsuario El ID del usuario que realizó la entrega.
     * @param idCentro El ID del centro donde se realizó la entrega.
     * @param canal El canal por el cual se realizó la entrega (APP, KIOSKO, OPERADOR).
     * @param puntosTotal El total de puntos obtenidos por la entrega.
     * @param items La lista de items entregados, representados como objetos EntregaItemResponse.
     */
    public EntregaResponse(String idEntrega, LocalDateTime fechaHora, String idUsuario, String idCentro, CanalEntrega canal, BigDecimal puntosTotal, List<EntregaItemResponse> items) {
        this.idEntrega = idEntrega;
        this.fechaHora = fechaHora;
        this.idUsuario = idUsuario;
        this.idCentro = idCentro;
        this.canal = canal;
        this.puntosTotal = puntosTotal;
        this.items = items;
    }

    public BigDecimal getPuntosTotal() {
        return puntosTotal;
    }

    public void setPuntosTotal(BigDecimal puntosTotal) {
        this.puntosTotal = puntosTotal;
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

    public CanalEntrega getCanal() {
        return canal;
    }

    public void setCanal(CanalEntrega canal) {
        this.canal = canal;
    }

    public List<EntregaItemResponse> getItems() {
        return items;
    }

    public void setItems(List<EntregaItemResponse> items) {
        this.items = items;
    }
}
