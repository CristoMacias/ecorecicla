package com.api.api.dto;

/**
 * DTO para representar la información del centro en el reporte mensual.
 * Contiene el ID del centro y su nombre.
 */
public class CentroDto {
    // Sub -DTO centro para reporte: id, nombre
    private String idCentro;
    private String nombre;

    /**
     * Constructor para crear un CentroDto con el ID del centro y su nombre.
     * @param idCentro
     * @param nombre
     */
    public CentroDto(String idCentro, String nombre) {
        this.idCentro = idCentro;
        this.nombre = nombre;
    }

    public CentroDto() {}

    // GETTERS Y SETTERS

    public String getIdCentro() {
        return idCentro;
    }

    public void setIdCentro(String idCentro) {
        this.idCentro = idCentro;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
}
