package com.api.api;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Clase principal de la aplicación Spring Boot.
 * Anotada con @SpringBootApplication para habilitar la configuración automática y el escaneo de componentes.
 */
@SpringBootApplication
public class ApiApplication {

    /**
     * Punto de entrada de la aplicación Spring Boot.
     * @param args argumentos de línea de comandos (no utilizados).
     */
    public static void main(String[] args) {
        SpringApplication.run(ApiApplication.class, args);
    }

}
