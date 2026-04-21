package com.api.api.xml;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;

import java.util.ArrayList;
import java.util.List;

@XmlAccessorType(XmlAccessType.FIELD)
public class ResiduosXml {
    // Contenedor lista<residuo>
    @XmlElement(name = "residuo")
    private List<ResiduoXml> residuos = new ArrayList<ResiduoXml>();

    public ResiduosXml() {}

    public List<ResiduoXml> getResiduos() {return residuos;}
    public void setResiduos(List<ResiduoXml> residuos) {this.residuos = residuos;}
}
