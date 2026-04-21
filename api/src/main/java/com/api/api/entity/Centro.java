package com.api.api.entity;

import jakarta.persistence.*;

/**
 * Entidad Centro, mapeada a la tabla "centro" en la base de datos.
 * Contiene información sobre los centros de reciclaje, con campos idCentro, nombre y activo.
 */
@Entity
@Table(name = "centro")
public class Centro {
    // Tabla centros: id, nombre, activo
    @Id
    @Column(name="id_centro", nullable = false)
    private String idCentro;
    @Column(nullable = false)
    private String nombre;
    @Column(nullable = false)
    private boolean activo;

    /**
     * Constructor vacío requerido por JPA.
     */
    protected Centro(){}

    /**
     * Constructor para crear un nuevo Centro con los campos idCentro, nombre y activo.
     *
     * @param idCentro el identificador único del centro
     * @param nombre   el nombre del centro
     * @param activo   el estado de actividad del centro
     */
    public Centro(String idCentro, String nombre, boolean activo){
        this.idCentro = idCentro;
        this.nombre = nombre;
        this.activo = activo;
    }


    // GETTERS Y SETTERS
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getIdCentro() {
        return idCentro;
    }

    public void setIdCentro(String idCentro) {
        this.idCentro = idCentro;
    }

    public boolean getActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }
}
