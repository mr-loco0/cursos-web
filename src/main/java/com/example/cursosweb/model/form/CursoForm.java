package com.example.cursosweb.model.form;

import com.example.cursosweb.model.Curso;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

/** Datos del formulario de cursos. Las anotaciones validan lo escrito antes de llamar al servicio web. */
public class CursoForm {

    @NotBlank(message = "Escribe el nombre del curso")
    @Size(max = 120, message = "El nombre no puede pasar de 120 caracteres")
    private String nombre;

    @Size(max = 500, message = "La descripción no puede pasar de 500 caracteres")
    private String descripcion;

    @Size(max = 120, message = "El nombre del instructor no puede pasar de 120 caracteres")
    private String instructor;

    @NotNull(message = "Indica cuántas personas caben en el curso")
    @Min(value = 1, message = "El cupo debe ser de al menos 1 persona")
    private Integer cupo;

    public CursoForm() {
    }

    /** Llena el formulario con los datos de un curso existente (para editarlo). */
    public static CursoForm desde(Curso curso) {
        CursoForm form = new CursoForm();
        form.setNombre(curso.getNombre());
        form.setDescripcion(curso.getDescripcion());
        form.setInstructor(curso.getInstructor());
        form.setCupo(curso.getCupo());
        return form;
    }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public String getInstructor() { return instructor; }
    public void setInstructor(String instructor) { this.instructor = instructor; }

    public Integer getCupo() { return cupo; }
    public void setCupo(Integer cupo) { this.cupo = cupo; }
}
