package com.example.cursosweb;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Punto de entrada de la aplicación web. Esta aplicación NO guarda datos: todo lo que muestra
 * lo pide al servicio web cursos-api (que debe estar encendido en el puerto 8080).
 */
@SpringBootApplication
public class CursosWebApplication {

    public static void main(String[] args) {
        SpringApplication.run(CursosWebApplication.class, args);
    }
}
