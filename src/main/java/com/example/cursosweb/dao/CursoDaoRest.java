package com.example.cursosweb.dao;

import com.example.cursosweb.model.Curso;
import com.example.cursosweb.model.form.CursoForm;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Repository;
import org.springframework.web.client.RestClient;

import java.util.List;

/** Implementación del DAO de cursos: cada operación es una llamada al servicio web (/api/cursos). */
@Repository
public class CursoDaoRest extends ClienteApi implements CursoDao {

    private final RestClient restClient;

    public CursoDaoRest(RestClient restClient) {
        this.restClient = restClient;
    }

    @Override
    public List<Curso> listar() {
        return llamar(() -> restClient.get().uri("/cursos")
                .retrieve()
                .body(new ParameterizedTypeReference<List<Curso>>() { }));
    }

    @Override
    public Curso buscar(Long id) {
        return llamar(() -> restClient.get().uri("/cursos/{id}", id)
                .retrieve()
                .body(Curso.class));
    }

    @Override
    public Curso crear(CursoForm form) {
        return llamar(() -> restClient.post().uri("/cursos")
                .contentType(MediaType.APPLICATION_JSON)
                .body(form)
                .retrieve()
                .body(Curso.class));
    }

    @Override
    public Curso actualizar(Long id, CursoForm form) {
        return llamar(() -> restClient.put().uri("/cursos/{id}", id)
                .contentType(MediaType.APPLICATION_JSON)
                .body(form)
                .retrieve()
                .body(Curso.class));
    }

    @Override
    public void eliminar(Long id) {
        ejecutar(() -> restClient.delete().uri("/cursos/{id}", id)
                .retrieve()
                .toBodilessEntity());
    }
}
