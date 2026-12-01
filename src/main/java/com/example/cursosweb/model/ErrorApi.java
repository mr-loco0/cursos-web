package com.example.cursosweb.model;

import java.util.List;

/** Formato de error que devuelve el servicio web (código, mensaje y detalles de validación). */
public class ErrorApi {

    private int estado;
    private String error;
    private String mensaje;
    private List<String> detalles;

    public ErrorApi() {
    }

    public int getEstado() { return estado; }
    public void setEstado(int estado) { this.estado = estado; }

    public String getError() { return error; }
    public void setError(String error) { this.error = error; }

    public String getMensaje() { return mensaje; }
    public void setMensaje(String mensaje) { this.mensaje = mensaje; }

    public List<String> getDetalles() { return detalles; }
    public void setDetalles(List<String> detalles) { this.detalles = detalles; }
}
