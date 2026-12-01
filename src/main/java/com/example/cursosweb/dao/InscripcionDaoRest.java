package com.example.cursosweb.dao;

import com.example.cursosweb.model.Inscripcion;
import com.example.cursosweb.model.form.InscripcionForm;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Repository;
import org.springframework.web.client.RestClient;

import java.util.List;

/** Implementación del DAO de inscripciones: llamadas al servicio web (/api/inscripciones). */
@Repository
public class InscripcionDaoRest extends ClienteApi implements InscripcionDao {

    private final RestClient restClient;

    public InscripcionDaoRest(RestClient restClient) {
        this.restClient = restClient;
    }

    @Override
    public List<Inscripcion> listar(Long cursoId) {
        String ruta = (cursoId == null) ? "/inscripciones" : "/inscripciones?cursoId=" + cursoId;
        return llamar(() -> restClient.get().uri(ruta)
                .retrieve()
                .body(new ParameterizedTypeReference<List<Inscripcion>>() { }));
    }

    @Override
    public Inscripcion crear(InscripcionForm form) {
        return llamar(() -> restClient.post().uri("/inscripciones")
                .contentType(MediaType.APPLICATION_JSON)
                .body(form)
                .retrieve()
                .body(Inscripcion.class));
    }

    @Override
    public void cancelar(Long id) {
        ejecutar(() -> restClient.delete().uri("/inscripciones/{id}", id)
                .retrieve()
                .toBodilessEntity());
    }
}
