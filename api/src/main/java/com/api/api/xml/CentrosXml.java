package com.api.api.xml;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;

import java.util.ArrayList;
import java.util.List;


@XmlAccessorType(XmlAccessType.FIELD)
public class CentrosXml {
    // Contenedor lista <centro>
    @XmlElement(name = "centro")
    private List<CentroXml> centros = new ArrayList<CentroXml>();

    public CentrosXml() {}

    public List<CentroXml> getCentros(){return centros;}
    public void setCentros(List<CentroXml> centros){this.centros = centros;}
}
