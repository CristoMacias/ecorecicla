package com.api.api.exception;

/**
 * Clase para representar una respuesta de error en formato JSON.
 * Contiene un campo "error" con el código de error para facilitar el consumo por parte del cliente.
 */
public class ErrorResponse {
    // {"error": "CODIGO_ERROR"} para consumo facil por el Cliente
    private String error;

    /** Constructores, getters y setters */
    public ErrorResponse() {
    }

    /**
     * Constructor para crear una respuesta de error con un mensaje específico.
     *
     * @param error el código de error que se incluirá en la respuesta
     */
    public ErrorResponse(String error) {
        this.error = error;
    }

    /**
     * Obtiene el código de error de la respuesta.
     *
     * @return el código de error
     */
    public String getError() {
        return error;
    }

    /**
     * Establece el código de error de la respuesta.
     *
     * @param error el código de error que se desea establecer
     */
    public void setError(String error) {
        this.error = error;
    }
}


