package com.example.cursosweb.model.form;

import com.example.cursosweb.model.Participante;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/** Datos del formulario de participantes. */
public class ParticipanteForm {

    @NotBlank(message = "Escribe el nombre completo")
    @Size(max = 120, message = "El nombre no puede pasar de 120 caracteres")
    private String nombre;

    @NotBlank(message = "Escribe el correo electrónico")
    @Email(message = "El correo no tiene un formato válido, por ejemplo nombre@correo.com")
    @Size(max = 150, message = "El correo no puede pasar de 150 caracteres")
    private String correo;

    public ParticipanteForm() {
    }

    /** Llena el formulario con los datos de un participante existente (para editarlo). */
    public static ParticipanteForm desde(Participante participante) {
        ParticipanteForm form = new ParticipanteForm();
        form.setNombre(participante.getNombre());
        form.setCorreo(participante.getCorreo());
        return form;
    }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = correo; }
}
