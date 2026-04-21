package com.api.api.xml;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "normativa")
@XmlAccessorType(XmlAccessType.FIELD)
public class NormativaXml {
    // <normativa> root con <centros> y <residuos>
    @XmlElement(name = "centros")
    private CentrosXml centros;

    @XmlElement(name = "residuos")
    private ResiduosXml residuos;

    public NormativaXml() {}

    public CentrosXml getCentros(){return centros;}
    public void setCentros(CentrosXml centros){this.centros = centros;}

    public ResiduosXml getResiduos(){return residuos;}
    public void setResiduos(ResiduosXml residuos){this.residuos = residuos;}
}
