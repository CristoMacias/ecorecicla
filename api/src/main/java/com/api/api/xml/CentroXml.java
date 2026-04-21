package com.api.api.xml;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlAttribute;
import jakarta.xml.bind.annotation.XmlElement;

@XmlAccessorType(XmlAccessType.FIELD)
public class CentroXml {
    //Elemento <centro id = "" activo=""> + <nombre>
    @XmlAttribute(name = "id")
    private String id;

    @XmlAttribute(name = "activo")
    private boolean activo;

    @XmlElement(name = "nombre")
    private String nombre;

    public CentroXml() {}

    public String getId(){return id;}
    public void setId(String id){this.id = id;}

    public boolean getActivo(){return activo;}
    public void setActivo(boolean activo){this.activo = activo;}

    public String getNombre(){return nombre;}
    public void setNombre(String nombre){this.nombre = nombre;}


}
