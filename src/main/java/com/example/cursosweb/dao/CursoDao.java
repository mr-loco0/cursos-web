package com.example.cursosweb.dao;

import com.example.cursosweb.model.Curso;
import com.example.cursosweb.model.form.CursoForm;

import java.util.List;

/**
 * DAO (Data Access Object) de cursos: define QUÉ operaciones existen sobre los datos,
 * sin importar de dónde vengan. Los controladores solo conocen esta interfaz.
 */
public interface CursoDao {

    List<Curso> listar();

    Curso buscar(Long id);

    Curso crear(CursoForm form);

    Curso actualizar(Long id, CursoForm form);

    void eliminar(Long id);
}
