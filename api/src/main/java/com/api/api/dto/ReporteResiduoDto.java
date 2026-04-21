package com.api.api.dto;

import com.api.api.entity.UnidadResiduo;

import java.math.BigDecimal;

/**
 * DTO para representar un reporte de residuo, con el id del residuo, nombre, unidad, cantidad total y puntos totales.
 */
public class ReporteResiduoDto {
    // Agregado por residuo : id, nombrem unidad, cantidadTotal, puntosTotal

    private String idResiduo;
    private String nombre;
    private UnidadResiduo unidad;
    private BigDecimal cantidadTotal;
    private BigDecimal puntosTotal;

    /**
     * Constructor vacío para crear un ReporteResiduoDto sin inicializar sus campos.
     */
    public ReporteResiduoDto() {}

    /**
     * Constructor para crear un ReporteResiduoDto con el id del residuo, nombre, unidad, cantidad total y puntos totales.
     * @param idResiduo
     * @param nombre
     * @param unidad
     * @param cantidadTotal
     * @param puntosTotal
     */
    public ReporteResiduoDto(String idResiduo, String nombre, UnidadResiduo unidad, BigDecimal cantidadTotal, BigDecimal puntosTotal) {
        this.idResiduo = idResiduo;
        this.nombre = nombre;
        this.unidad = unidad;
        this.cantidadTotal = cantidadTotal;
        this.puntosTotal = puntosTotal;
    }

    // GETTERS Y SETTERS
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

    public UnidadResiduo getUnidad() {
        return unidad;
    }

    public void setUnidad(UnidadResiduo unidad) {
        this.unidad = unidad;
    }

    public BigDecimal getCantidadTotal() {
        return cantidadTotal;
    }

    public void setCantidadTotal(BigDecimal cantidad) {
        this.cantidadTotal = cantidad;
    }

    public BigDecimal getPuntosTotal() {
        return puntosTotal;
    }

    public void setPuntosTotal(BigDecimal puntosTotal) {
        this.puntosTotal = puntosTotal;
    }
}
