package com.diaz.edgar.service.api.gateway;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Clase principal de la aplicación InterviewApiGateway.
 * Esta clase inicia el servidor Spring Boot y configura la aplicación API Gateway.
 * 
 * @author Edgar Diaz
 * @version 1.0
 */
@SpringBootApplication
public class InterviewApiGatewayApplication {

    /**
     * Punto de entrada principal para la aplicación Spring Boot.
     * 
     * @param args Argumentos de línea de comandos pasados a la aplicación
     */
    public static void main(String[] args) {
        // Inicia la aplicación Spring Boot
        SpringApplication.run(InterviewApiGatewayApplication.class, args);
    }

}
