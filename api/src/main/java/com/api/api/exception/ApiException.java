package com.api.api.exception;

import org.springframework.http.HttpStatus;

/**
 * Excepción personalizada para errores de la API, con código de error y estado HTTP.
 */
public class ApiException extends RuntimeException {

    private final HttpStatus status;
    private final String code;

    /**
     * Constructor para ApiException.
     *
     * @param status el estado HTTP asociado a la excepción
     * @param code   el código de error específico de la aplicación
     */
    public ApiException(HttpStatus status, String code) {
        super(code); // mensaje de la excepción
        this.status = status;
        this.code = code;
    }

    /**
     * Obtiene el estado HTTP asociado a la excepción.
     *
     * @return el estado HTTP
     */
    public HttpStatus getStatus() {
        return status;
    }

    /**
     * Obtiene el código de error específico de la aplicación.
     *
     * @return el código de error
     */
    public String getCode() {
        return code;
    }
}