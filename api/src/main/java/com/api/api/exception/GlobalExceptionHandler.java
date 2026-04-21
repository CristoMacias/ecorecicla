package com.api.api.exception;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 * Maneja excepciones globalmente en la aplicación, mapeando ApiException, errores de validación y otros errores genéricos.
 */
@RestControllerAdvice
public class GlobalExceptionHandler {
    // @RestControllerAdvice: mapea ApiException, validation y genericos
    @ExceptionHandler(ApiException.class)
    public ResponseEntity<ErrorResponse> handleApiException(ApiException e){

        ErrorResponse error = new ErrorResponse();

        return ResponseEntity.status(e.getStatus()).body(new ErrorResponse(e.getCode()));

    }

    /**
     * Necesario para manejar errores de validación cuando utilizamos algunos como Valid
     * @param ex
     * @return
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleValidationException(MethodArgumentNotValidException ex) {

        return ResponseEntity
                .status(400)
                .body(new ErrorResponse("ITEM_INVALIDO"));
    }
}
