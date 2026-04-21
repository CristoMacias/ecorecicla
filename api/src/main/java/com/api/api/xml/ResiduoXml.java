package com.api.api.xml;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlAttribute;
import jakarta.xml.bind.annotation.XmlElement;

import java.math.BigDecimal;

@XmlAccessorType(XmlAccessType.FIELD)
public class ResiduoXml {
    // Elemento <residuo id="" activo="" unidad=""> + <nombre>
    @XmlAttribute(name = "id")
    private String id;
    @XmlAttribute(name = "activo")
    private boolean activo;
    @XmlAttribute(name = "unidad")
    private String unidad;
    @XmlElement(name = "nombre")
    private String nombre;
    @XmlElement(name = "puntosPorUnidad")
    private BigDecimal puntosPorUnidad;

    public ResiduoXml() {}

    public String getId() {return id;}
    public void setId(String id) {this.id = id;}

    public boolean getActivo() {return activo;}
    public void setActivo(boolean activo) {this.activo = activo;}

    public String getUnidad() {return unidad;}
    public void setKg(String kg) {this.unidad = kg;}

    public String getNombre() {return nombre;}
    public void setNombre(String nombre) {this.nombre = nombre;}

    public BigDecimal getPuntosPorUnidad() {return puntosPorUnidad;}
    public void setPuntosPorUnidad(BigDecimal puntosPorUnidad) {this.puntosPorUnidad = puntosPorUnidad;}

}
