package com.example.cursosweb.model;

/** Inscripción tal como la devuelve el servicio web (ya incluye los nombres del curso y la persona). */
public class Inscripcion {

    private Long id;
    private Long cursoId;
    private String cursoNombre;
    private Long participanteId;
    private String participanteNombre;
    private String participanteCorreo;
    /** Fecha en formato ISO (por ejemplo 2026-11-27T19:07:48); se muestra tal cual, recortada, en la página. */
    private String fechaInscripcion;

    public Inscripcion() {
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getCursoId() { return cursoId; }
    public void setCursoId(Long cursoId) { this.cursoId = cursoId; }

    public String getCursoNombre() { return cursoNombre; }
    public void setCursoNombre(String cursoNombre) { this.cursoNombre = cursoNombre; }

    public Long getParticipanteId() { return participanteId; }
    public void setParticipanteId(Long participanteId) { this.participanteId = participanteId; }

    public String getParticipanteNombre() { return participanteNombre; }
    public void setParticipanteNombre(String participanteNombre) { this.participanteNombre = participanteNombre; }

    public String getParticipanteCorreo() { return participanteCorreo; }
    public void setParticipanteCorreo(String participanteCorreo) { this.participanteCorreo = participanteCorreo; }

    public String getFechaInscripcion() { return fechaInscripcion; }
    public void setFechaInscripcion(String fechaInscripcion) { this.fechaInscripcion = fechaInscripcion; }
}
