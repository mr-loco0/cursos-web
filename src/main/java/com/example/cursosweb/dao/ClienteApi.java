package com.example.cursosweb.dao;

import com.example.cursosweb.exception.ApiException;
import com.example.cursosweb.model.ErrorApi;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestClientResponseException;

import java.util.function.Supplier;

/**
 * Base común de los DAO: ejecuta una llamada al servicio web y traduce los errores
 * a un ApiException con un mensaje listo para mostrar al usuario.
 */
public abstract class ClienteApi {

    /** Ejecuta una petición que devuelve un resultado. */
    protected <T> T llamar(Supplier<T> peticion) {
        try {
            return peticion.get();
        } catch (RestClientResponseException ex) {
            // El servicio respondió con un error (400, 404, 409...): se lee su mensaje.
            throw new ApiException(extraerMensaje(ex));
        } catch (ResourceAccessException ex) {
            // No hubo respuesta: el servicio está apagado o la dirección es incorrecta.
            throw new ApiException("No se pudo conectar con el servicio web. "
                    + "Verifica que cursos-api esté encendido en el puerto 8080.");
        }
    }

    /** Ejecuta una petición que no devuelve nada (por ejemplo, eliminar). */
    protected void ejecutar(Runnable peticion) {
        llamar(() -> {
            peticion.run();
            return null;
        });
    }

    private String extraerMensaje(RestClientResponseException ex) {
        ErrorApi error = null;
        try {
            error = ex.getResponseBodyAs(ErrorApi.class);
        } catch (RuntimeException ignorada) {
            // Si el cuerpo no se puede leer, se usa el mensaje genérico de abajo.
        }
        if (error != null && error.getMensaje() != null) {
            return error.getMensaje();
        }
        return "El servicio web respondió con un error (código " + ex.getStatusCode().value() + ").";
    }
}
