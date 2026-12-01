package com.example.cursosweb.exception;

import org.springframework.http.HttpStatus;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;

/**
 * Si una página no puede cargar sus datos porque el servicio web no responde,
 * se muestra una pantalla amable que explica qué pasó y cómo resolverlo.
 */
@ControllerAdvice
public class ManejadorErrores {

    @ExceptionHandler(ApiException.class)
    @ResponseStatus(HttpStatus.SERVICE_UNAVAILABLE)
    public String servicioNoDisponible(ApiException ex, Model model) {
        model.addAttribute("mensaje", ex.getMessage());
        return "error-servicio";
    }
}
