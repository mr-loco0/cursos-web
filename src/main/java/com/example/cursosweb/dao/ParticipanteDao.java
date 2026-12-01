package com.example.cursosweb.dao;

import com.example.cursosweb.model.Participante;
import com.example.cursosweb.model.form.ParticipanteForm;

import java.util.List;

/** DAO de participantes (ver CursoDao para la explicación del patrón). */
public interface ParticipanteDao {

    List<Participante> listar();

    Participante buscar(Long id);

    Participante crear(ParticipanteForm form);

    Participante actualizar(Long id, ParticipanteForm form);

    void eliminar(Long id);
}
