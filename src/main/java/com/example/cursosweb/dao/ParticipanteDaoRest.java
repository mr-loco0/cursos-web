package com.example.cursosweb.dao;

import com.example.cursosweb.model.Participante;
import com.example.cursosweb.model.form.ParticipanteForm;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Repository;
import org.springframework.web.client.RestClient;

import java.util.List;

/** Implementación del DAO de participantes: llamadas al servicio web (/api/participantes). */
@Repository
public class ParticipanteDaoRest extends ClienteApi implements ParticipanteDao {

    private final RestClient restClient;

    public ParticipanteDaoRest(RestClient restClient) {
        this.restClient = restClient;
    }

    @Override
    public List<Participante> listar() {
        return llamar(() -> restClient.get().uri("/participantes")
                .retrieve()
                .body(new ParameterizedTypeReference<List<Participante>>() { }));
    }

    @Override
    public Participante buscar(Long id) {
        return llamar(() -> restClient.get().uri("/participantes/{id}", id)
                .retrieve()
                .body(Participante.class));
    }

    @Override
    public Participante crear(ParticipanteForm form) {
        return llamar(() -> restClient.post().uri("/participantes")
                .contentType(MediaType.APPLICATION_JSON)
                .body(form)
                .retrieve()
                .body(Participante.class));
    }

    @Override
    public Participante actualizar(Long id, ParticipanteForm form) {
        return llamar(() -> restClient.put().uri("/participantes/{id}", id)
                .contentType(MediaType.APPLICATION_JSON)
                .body(form)
                .retrieve()
                .body(Participante.class));
    }

    @Override
    public void eliminar(Long id) {
        ejecutar(() -> restClient.delete().uri("/participantes/{id}", id)
                .retrieve()
                .toBodilessEntity());
    }
}
