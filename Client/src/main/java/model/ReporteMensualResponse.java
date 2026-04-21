package model;

import java.math.BigDecimal;
import java.util.List;

/**
 * POJO para representar la respuesta del reporte mensual, incluyendo el centro, el mes, el total de entregas, los puntos totales y el detalle por residuo.
 */
public class ReporteMensualResponse {
    // POJO para parsear el JSON del reporte mensual (para convertir a XML).

    private CentroDto centro;
    private String mes;
    private int totalEntregas;
    private BigDecimal puntosTotales;
    private List<ReporteResiduoDto> porResiduo;

    public ReporteMensualResponse(){}

    public ReporteMensualResponse(CentroDto centro, String mes, int totalEntregas, BigDecimal puntosTotales, List<ReporteResiduoDto> porResiduo) {
        this.centro = centro;
        this.mes = mes;
        this.totalEntregas = totalEntregas;
        this.puntosTotales = puntosTotales;
        this.porResiduo = porResiduo;
    }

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

    public BigDecimal getPuntosTotales() {
        return puntosTotales;
    }

    public void setPuntosTotales(BigDecimal puntosTotales) {
        this.puntosTotales = puntosTotales;
    }

    public int getTotalEntregas() {
        return totalEntregas;
    }

    public void setTotalEntregas(int totalEntregas) {
        this.totalEntregas = totalEntregas;
    }

    public List<ReporteResiduoDto> getPorResiduo() {
        return porResiduo;
    }

    public void setPorResiduo(List<ReporteResiduoDto> porResiduo) {
        this.porResiduo = porResiduo;
    }
}
