package com.api.api.dto;

import java.math.BigDecimal;

/**
 * DTO para representar la respuesta de la importación de entregas.
 * Contiene el número de entregas importadas, rechazadas y los puntos totales importados.
 */
public class EntregasImportResponse {
    // respuesta batch: importadas, rechazadas (MVP 0), puntosTotalesImportados

    private int importadas;
    private int rechazadas;
    private BigDecimal puntosTotalesImportados;

    /**
     * Constructor para crear una respuesta de importación de entregas con el número de entregas importadas, rechazadas y los puntos totales importados.
     * @param importadas Número de entregas importadas exitosamente.
     * @param rechazadas Número de entregas rechazadas durante la importación.
     * @param puntosTotalesImportados Total de puntos importados a partir de las entregas exitosas.
     */
    public EntregasImportResponse(int importadas, int rechazadas, BigDecimal puntosTotalesImportados) {
        this.importadas = importadas;
        this.rechazadas = rechazadas;
        this.puntosTotalesImportados = puntosTotalesImportados;
    }

    // GETTERS Y SETTERS

    public EntregasImportResponse() {}

    public int getImportadas() {
        return importadas;
    }

    public void setImportadas(int importadas) {
        this.importadas = importadas;
    }

    public int getRechazadas() {
        return rechazadas;
    }

    public void setRechazadas(int rechazadas) {
        this.rechazadas = rechazadas;
    }

    public BigDecimal getPuntosTotalesImportados() {
        return puntosTotalesImportados;
    }

    public void setPuntosTotalesImportados(BigDecimal puntosTotalesImportados) {
        this.puntosTotalesImportados = puntosTotalesImportados;
    }

    public void sumarEntrega(){
        this.importadas++;
    }


}
