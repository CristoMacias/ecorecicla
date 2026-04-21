package model;

import java.math.BigDecimal;

/**
 * DTO para representar un reporte de residuos, incluyendo el id del residuo, su nombre, unidad de medida, cantidad total entregada y puntos totales obtenidos.
 */
public class ReporteResiduoDto {

    private String idResiduo;
    private String nombre;
    private String unidad;
    private BigDecimal cantidadTotal;
    private BigDecimal puntosTotal;

    public ReporteResiduoDto() {}

    public ReporteResiduoDto(String idResiduo, String nombre, String unidad, BigDecimal cantidadTotal, BigDecimal puntosTotal) {
        this.idResiduo = idResiduo;
        this.nombre = nombre;
        this.unidad = unidad;
        this.cantidadTotal = cantidadTotal;
        this.puntosTotal = puntosTotal;
    }

    public String getIdResiduo() {
        return idResiduo;
    }

    public void setIdResiduo(String idResiduo) {
        this.idResiduo = idResiduo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getUnidad() {
        return unidad;
    }

    public void setUnidad(String unidad) {
        this.unidad = unidad;
    }

    public BigDecimal getCantidadTotal() {
        return cantidadTotal;
    }

    public void setCantidadTotal(BigDecimal cantidadTotal) {
        this.cantidadTotal = cantidadTotal;
    }

    public BigDecimal getPuntosTotal() {
        return puntosTotal;
    }

    public void setPuntosTotal(BigDecimal puntosTotal) {
        this.puntosTotal = puntosTotal;
    }
}
