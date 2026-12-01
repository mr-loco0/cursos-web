package com.example.cursosweb.model.form;

import jakarta.validation.constraints.NotNull;

/** Datos del formulario de inscripción: qué persona entra a qué curso. */
public class InscripcionForm {

    @NotNull(message = "Selecciona un curso")
    private Long cursoId;

    @NotNull(message = "Selecciona un participante")
    private Long participanteId;

    public InscripcionForm() {
    }

    public Long getCursoId() { return cursoId; }
    public void setCursoId(Long cursoId) { this.cursoId = cursoId; }

    public Long getParticipanteId() { return participanteId; }
    public void setParticipanteId(Long participanteId) { this.participanteId = participanteId; }
}
