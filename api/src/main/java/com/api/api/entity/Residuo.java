package com.api.api.entity;

import jakarta.persistence.*;

import java.math.BigDecimal;
/**
 * Entidad Residuo que representa un tipo de residuo con su nombre, unidad de medida, puntos por unidad y estado activo.
 */
@Entity
@Table(name = "residuo")
public class Residuo {
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getIdResiduo() {
        return idResiduo;
    }

    public void setIdResiduo(String idResiduo) {
        this.idResiduo = idResiduo;
    }

    public UnidadResiduo getUnidad() {
        return unidad;
    }

    public void setUnidad(UnidadResiduo unidad) {
        this.unidad = unidad;
    }

    public BigDecimal getPuntosPorUnidad() {
        return puntosPorUnidad;
    }

    public void setPuntosPorUnidad(BigDecimal puntosPorUnidad) {
        this.puntosPorUnidad = puntosPorUnidad;
    }

    public boolean isActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }

    // Tabla resiudos: id, nombre, unidad(kg/ud), puntosPorUnidad, activo
    @Id
    @Column(name = "id_residuo", nullable = false)
    private String idResiduo;
    @Column(nullable = false)
    private String nombre;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private UnidadResiduo unidad;
    @Column(nullable = false)
    private BigDecimal puntosPorUnidad;
    @Column(nullable = false)
    private boolean activo;

    protected Residuo(){}

    public Residuo(String idResiduo, String nombre, UnidadResiduo unidad, BigDecimal puntos_total, Boolean activo){
        this.idResiduo = idResiduo;
        this.nombre = nombre;
        this.unidad = unidad;
        this.puntosPorUnidad = puntos_total;
        this.activo = activo;
    }
}
