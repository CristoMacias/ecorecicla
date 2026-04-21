package com.api.api.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

/**
 * DTO para representar la respuesta del reporte mensual, que incluye información del centro, mes, total de entregas, puntos totales y detalles por residuo.
 */
public class ReporteMensualResponse {
    // Respuesta reporte mensual: centro, mes, totalEntregas, puntosTotales, porResiduo
    private CentroDto centro;
    private String mes;
    private int totalEntregas;
    private BigDecimal puntosTotales;
    private List<ReporteResiduoDto> porResiduo;

    /** Constructor vacío para frameworks que lo requieran. */
    public ReporteMensualResponse(){}

    /**
     * Constructor para crear un ReporteMensualResponse con todos los campos necesarios.
     *
     * @param centro El DTO del centro para el cual se generó el reporte.
     * @param mes El mes en formato "YYYY-MM" para el cual se generó el reporte.
     * @param totalEntregas El total de entregas realizadas en ese mes para ese centro.
     * @param puntosTotales Los puntos totales acumulados por las entregas en ese mes para ese centro.
     * @param porResiduo Una lista de ReporteResiduoDto que contiene el desglose por residuo.
     */
    public ReporteMensualResponse(CentroDto centro, String mes, int totalEntregas, BigDecimal puntosTotales, List<ReporteResiduoDto> porResiduo) {
        this.centro = centro;
        this.mes = mes;
        this.totalEntregas = totalEntregas;
        this.puntosTotales = puntosTotales;
        this.porResiduo = porResiduo;
    }

    // GETTERS Y SETTERS

    public CentroDto getCentro() {
        return centro;
    }

    public void setCentro(CentroDto centro) {
        this.centro = centro;
    }

    public String getMes() {
        return mes;
    }

    public void setMes(String mes) {
        this.mes = mes;
    }

    public int getTotalEntregas() {
        return totalEntregas;
    }

    public void setTotalEntregas(int totalEntregas) {
        this.totalEntregas = totalEntregas;
    }

    public BigDecimal getPuntosTotales() {
        return puntosTotales;
    }

    public void setPuntosTotales(BigDecimal puntosTotales) {
        this.puntosTotales = puntosTotales;
    }

    public List<ReporteResiduoDto> getPorResiduo() {
        return porResiduo;
    }

    public void setPorResiduo(List<ReporteResiduoDto> porResiduo) {
        this.porResiduo = porResiduo;
    }
}
