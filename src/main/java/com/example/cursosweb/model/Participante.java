package com.example.cursosweb.model;

/** Participante tal como lo devuelve el servicio web. */
public class Participante {

    private Long id;
    private String nombre;
    private String correo;

    public Participante() {
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = correo; }
}
