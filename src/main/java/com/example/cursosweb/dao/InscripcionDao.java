package com.example.cursosweb.dao;

import com.example.cursosweb.model.Inscripcion;
import com.example.cursosweb.model.form.InscripcionForm;

import java.util.List;

/** DAO de inscripciones (ver CursoDao para la explicación del patrón). */
public interface InscripcionDao {

    /** Lista las inscripciones; si cursoId no es nulo, solo las de ese curso. */
    List<Inscripcion> listar(Long cursoId);

    Inscripcion crear(InscripcionForm form);

    void cancelar(Long id);
}
