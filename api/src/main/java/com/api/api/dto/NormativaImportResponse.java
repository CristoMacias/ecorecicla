package com.api.api.dto;

/**
 * DTO para representar la respuesta al importar normativa, con el número de centros y residuos cargados.
 */
public class NormativaImportResponse {
    // Respuesta al importar normativa, centrosCargados, residuosCargados
    private int centrosCargados;
    private int residuosCargados;
    /**
     * Constructor para inicializar la respuesta de importación de normativa con valores predeterminados.
     * Inicializa centrosCargados y residuosCargados a 0.
     */
    public NormativaImportResponse(){
        this.centrosCargados = 0;
        this.residuosCargados = 0;
    }


    // GETTERS Y SETTERS
    public int getCentrosCargados() {
        return centrosCargados;
    }

    public void setCentrosCargados(int centrosCargados) {
        this.centrosCargados = centrosCargados;
    }

    public int getResiduosCargados() {
        return residuosCargados;
    }

    public void setResiduosCargados(int residuosCargados) {
        this.residuosCargados = residuosCargados;
    }

    public void sumarCentros(){
        this.centrosCargados++;
    }

    public void sumarResiduos(){
        this.residuosCargados++;
    }



}
