package com.example.cursosweb.exception;

/**
 * Error al comunicarse con el servicio web: puede ser una regla del negocio rechazada
 * (curso lleno, inscripción duplicada...) o que el servicio no esté disponible.
 * El mensaje ya está escrito para mostrarse al usuario.
 */
public class ApiException extends RuntimeException {

    public ApiException(String mensaje) {
        super(mensaje);
    }
}
