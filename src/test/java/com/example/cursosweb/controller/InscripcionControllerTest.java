package com.example.cursosweb.controller;

import com.example.cursosweb.dao.CursoDao;
import com.example.cursosweb.dao.InscripcionDao;
import com.example.cursosweb.dao.ParticipanteDao;
import com.example.cursosweb.exception.ApiException;
import com.example.cursosweb.model.Inscripcion;
import com.example.cursosweb.model.form.InscripcionForm;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.flash;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.model;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

/** Pruebas del controlador de inscripciones: cómo reacciona a las respuestas del servicio web. */
@ExtendWith(MockitoExtension.class)
class InscripcionControllerTest {

    @Mock
    private InscripcionDao inscripcionDao;

    @Mock
    private CursoDao cursoDao;

    @Mock
    private ParticipanteDao participanteDao;

    private MockMvc mockMvc;

    @BeforeEach
    void preparar() {
        mockMvc = MockMvcBuilders
                .standaloneSetup(new InscripcionController(inscripcionDao, cursoDao, participanteDao))
                .build();
    }

    @Test
    void siFaltanDatosVuelveAlFormulario() throws Exception {
        mockMvc.perform(post("/inscripciones"))
                .andExpect(status().isOk())
                .andExpect(view().name("inscripciones/form"))
                .andExpect(model().attributeHasFieldErrors("inscripcionForm", "cursoId", "participanteId"));
    }

    @Test
    void unaInscripcionDuplicadaMuestraElMensajeDelServicio() throws Exception {
        when(inscripcionDao.crear(any(InscripcionForm.class)))
                .thenThrow(new ApiException("Juan Pérez ya está inscrito en el curso Excel básico"));

        mockMvc.perform(post("/inscripciones").param("cursoId", "1").param("participanteId", "1"))
                .andExpect(status().isOk())
                .andExpect(view().name("inscripciones/form"))
                .andExpect(model().attribute("errorApi", "Juan Pérez ya está inscrito en el curso Excel básico"));
    }

    @Test
    void unaInscripcionCorrectaRedirigeALaListaDelCurso() throws Exception {
        Inscripcion creada = new Inscripcion();
        creada.setCursoId(1L);
        creada.setCursoNombre("Excel básico");
        creada.setParticipanteNombre("Juan Pérez");
        when(inscripcionDao.crear(any(InscripcionForm.class))).thenReturn(creada);

        mockMvc.perform(post("/inscripciones").param("cursoId", "1").param("participanteId", "1"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/inscripciones?cursoId=1"))
                .andExpect(flash().attributeExists("exito"));
    }

    @Test
    void cancelarUnaInscripcionRedirigeALaLista() throws Exception {
        mockMvc.perform(post("/inscripciones/5/cancelar"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/inscripciones"))
                .andExpect(flash().attributeExists("exito"));
    }
}
