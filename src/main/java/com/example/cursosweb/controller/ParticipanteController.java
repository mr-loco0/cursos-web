package com.example.cursosweb.controller;

import com.example.cursosweb.dao.ParticipanteDao;
import com.example.cursosweb.exception.ApiException;
import com.example.cursosweb.model.Participante;
import com.example.cursosweb.model.form.ParticipanteForm;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

/** Controlador de participantes: misma estructura que CursoController. */
@Controller
@RequestMapping("/participantes")
public class ParticipanteController {

    private final ParticipanteDao participanteDao;

    public ParticipanteController(ParticipanteDao participanteDao) {
        this.participanteDao = participanteDao;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("participantes", participanteDao.listar());
        return "participantes/lista";
    }

    @GetMapping("/nuevo")
    public String nuevo(Model model) {
        model.addAttribute("participanteForm", new ParticipanteForm());
        prepararFormulario(model, "Registrar participante", "/participantes");
        return "participantes/form";
    }

    @PostMapping
    public String crear(@Valid @ModelAttribute("participanteForm") ParticipanteForm form,
                        BindingResult resultado, Model model, RedirectAttributes flash) {
        if (resultado.hasErrors()) {
            prepararFormulario(model, "Registrar participante", "/participantes");
            return "participantes/form";
        }
        try {
            Participante creado = participanteDao.crear(form);
            flash.addFlashAttribute("exito", "Se registró a " + creado.getNombre() + ".");
            return "redirect:/participantes";
        } catch (ApiException e) {
            model.addAttribute("errorApi", e.getMessage());
            prepararFormulario(model, "Registrar participante", "/participantes");
            return "participantes/form";
        }
    }

    @GetMapping("/{id}/editar")
    public String editar(@PathVariable Long id, Model model) {
        model.addAttribute("participanteForm", ParticipanteForm.desde(participanteDao.buscar(id)));
        prepararFormulario(model, "Editar participante", "/participantes/" + id);
        return "participantes/form";
    }

    @PostMapping("/{id}")
    public String actualizar(@PathVariable Long id,
                             @Valid @ModelAttribute("participanteForm") ParticipanteForm form,
                             BindingResult resultado, Model model, RedirectAttributes flash) {
        if (resultado.hasErrors()) {
            prepararFormulario(model, "Editar participante", "/participantes/" + id);
            return "participantes/form";
        }
        try {
            participanteDao.actualizar(id, form);
            flash.addFlashAttribute("exito", "Se guardaron los cambios del participante.");
            return "redirect:/participantes";
        } catch (ApiException e) {
            model.addAttribute("errorApi", e.getMessage());
            prepararFormulario(model, "Editar participante", "/participantes/" + id);
            return "participantes/form";
        }
    }

    @PostMapping("/{id}/eliminar")
    public String eliminar(@PathVariable Long id, RedirectAttributes flash) {
        try {
            participanteDao.eliminar(id);
            flash.addFlashAttribute("exito", "Se eliminó al participante.");
        } catch (ApiException e) {
            flash.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/participantes";
    }

    private void prepararFormulario(Model model, String titulo, String accion) {
        model.addAttribute("titulo", titulo);
        model.addAttribute("accion", accion);
    }
}
