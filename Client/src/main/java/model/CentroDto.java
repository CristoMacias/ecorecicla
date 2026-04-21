package model;

/**
 * DTO (Data Transfer Object) para representar la información de un centro de reciclaje.
 * Contiene el ID del centro y su nombre.
 */
public class CentroDto {

    private String idCentro;
    private String nombre;

    public CentroDto() {}

    public CentroDto(String idCentro, String nombre) {
        this.idCentro = idCentro;
        this.nombre = nombre;
    }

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
