package com.example.cursosweb.controller;

import com.example.cursosweb.dao.CursoDao;
import com.example.cursosweb.exception.ApiException;
import com.example.cursosweb.model.Curso;
import com.example.cursosweb.model.form.CursoForm;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.flash;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.model;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

/**
 * Pruebas del controlador de cursos. El DAO se reemplaza por un doble (mock), así que
 * no hace falta tener encendido el servicio web: se prueba solo la lógica del controlador.
 */
@ExtendWith(MockitoExtension.class)
class CursoControllerTest {

    @Mock
    private CursoDao cursoDao;

    private MockMvc mockMvc;

    @BeforeEach
    void preparar() {
        mockMvc = MockMvcBuilders.standaloneSetup(new CursoController(cursoDao)).build();
    }

    private Curso cursoDePrueba() {
        Curso curso = new Curso();
        curso.setId(1L);
        curso.setNombre("Excel básico");
        curso.setCupo(20);
        curso.setInscritos(12);
        curso.setCuposDisponibles(8);
        return curso;
    }

    @Test
    void listarMuestraLaVistaConLosCursosYLosTotales() throws Exception {
        when(cursoDao.listar()).thenReturn(List.of(cursoDePrueba()));

        mockMvc.perform(get("/cursos"))
                .andExpect(status().isOk())
                .andExpect(view().name("cursos/lista"))
                .andExpect(model().attributeExists("cursos"))
                .andExpect(model().attribute("totalDisponibles", 8L))
                .andExpect(model().attribute("totalInscritos", 12L));
    }

    @Test
    void crearConDatosInvalidosVuelveAlFormularioConErrores() throws Exception {
        mockMvc.perform(post("/cursos").param("nombre", "").param("cupo", "0"))
                .andExpect(status().isOk())
                .andExpect(view().name("cursos/form"))
                .andExpect(model().attributeHasFieldErrors("cursoForm", "nombre", "cupo"));
    }

    @Test
    void crearCorrectamenteRedirigeALaListaConUnAviso() throws Exception {
        when(cursoDao.crear(any(CursoForm.class))).thenReturn(cursoDePrueba());

        mockMvc.perform(post("/cursos").param("nombre", "Excel básico").param("cupo", "20"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/cursos"))
                .andExpect(flash().attributeExists("exito"));
    }

    @Test
    void siElServicioRechazaLaOperacionSeMuestraSuMensaje() throws Exception {
        when(cursoDao.crear(any(CursoForm.class)))
                .thenThrow(new ApiException("No se pudo guardar el curso"));

        mockMvc.perform(post("/cursos").param("nombre", "Excel básico").param("cupo", "20"))
                .andExpect(status().isOk())
                .andExpect(view().name("cursos/form"))
                .andExpect(model().attribute("errorApi", "No se pudo guardar el curso"));
    }
}
