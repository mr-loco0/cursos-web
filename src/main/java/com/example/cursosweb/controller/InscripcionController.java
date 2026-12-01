package com.example.cursosweb.controller;

import com.example.cursosweb.dao.CursoDao;
import com.example.cursosweb.dao.InscripcionDao;
import com.example.cursosweb.dao.ParticipanteDao;
import com.example.cursosweb.exception.ApiException;
import com.example.cursosweb.model.Inscripcion;
import com.example.cursosweb.model.form.InscripcionForm;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

/**
 * Controlador de inscripciones. Las reglas (sin duplicados y sin pasar el cupo) las aplica
 * el servicio web; aquí solo se muestran sus respuestas de forma clara.
 */
@Controller
@RequestMapping("/inscripciones")
public class InscripcionController {

    private final InscripcionDao inscripcionDao;
    private final CursoDao cursoDao;
    private final ParticipanteDao participanteDao;

    public InscripcionController(InscripcionDao inscripcionDao, CursoDao cursoDao,
                                 ParticipanteDao participanteDao) {
        this.inscripcionDao = inscripcionDao;
        this.cursoDao = cursoDao;
        this.participanteDao = participanteDao;
    }

    /** Lista de inscripciones, con filtro opcional por curso. */
    @GetMapping
    public String listar(@RequestParam(required = false) Long cursoId, Model model) {
        model.addAttribute("inscripciones", inscripcionDao.listar(cursoId));
        model.addAttribute("cursos", cursoDao.listar());
        model.addAttribute("cursoSeleccionado", cursoId);
        return "inscripciones/lista";
    }

    /** Formulario para inscribir; puede llegar con el curso o la persona ya elegidos. */
    @GetMapping("/nueva")
    public String nueva(@RequestParam(required = false) Long cursoId,
                        @RequestParam(required = false) Long participanteId, Model model) {
        InscripcionForm form = new InscripcionForm();
        form.setCursoId(cursoId);
        form.setParticipanteId(participanteId);
        model.addAttribute("inscripcionForm", form);
        cargarListas(model);
        return "inscripciones/form";
    }

    @PostMapping
    public String inscribir(@Valid @ModelAttribute("inscripcionForm") InscripcionForm form,
                            BindingResult resultado, Model model, RedirectAttributes flash) {
        if (resultado.hasErrors()) {
            cargarListas(model);
            return "inscripciones/form";
        }
        try {
            Inscripcion creada = inscripcionDao.crear(form);
            flash.addFlashAttribute("exito", creada.getParticipanteNombre()
                    + " quedó inscrito en " + creada.getCursoNombre() + ".");
            return "redirect:/inscripciones?cursoId=" + creada.getCursoId();
        } catch (ApiException e) {
            model.addAttribute("errorApi", e.getMessage());
            cargarListas(model);
            return "inscripciones/form";
        }
    }

    @PostMapping("/{id}/cancelar")
    public String cancelar(@PathVariable Long id, RedirectAttributes flash) {
        try {
            inscripcionDao.cancelar(id);
            flash.addFlashAttribute("exito", "Se canceló la inscripción y se liberó el lugar.");
        } catch (ApiException e) {
            flash.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/inscripciones";
    }

    /** Las listas desplegables del formulario necesitan los cursos y los participantes. */
    private void cargarListas(Model model) {
        model.addAttribute("cursos", cursoDao.listar());
        model.addAttribute("participantes", participanteDao.listar());
    }
}
