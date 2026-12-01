package com.example.cursosweb.controller;

import com.example.cursosweb.dao.CursoDao;
import com.example.cursosweb.exception.ApiException;
import com.example.cursosweb.model.Curso;
import com.example.cursosweb.model.form.CursoForm;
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

import java.util.List;

/**
 * Controlador de cursos (la "C" de MVC): recibe lo que pide el navegador, usa el DAO para
 * obtener o guardar datos y elige la plantilla HTML (la "V") que los muestra.
 */
@Controller
@RequestMapping("/cursos")
public class CursoController {

    private final CursoDao cursoDao;

    public CursoController(CursoDao cursoDao) {
        this.cursoDao = cursoDao;
    }

    /** Lista de cursos con sus lugares disponibles. */
    @GetMapping
    public String listar(Model model) {
        List<Curso> cursos = cursoDao.listar();
        model.addAttribute("cursos", cursos);
        model.addAttribute("totalDisponibles", cursos.stream().mapToLong(Curso::getCuposDisponibles).sum());
        model.addAttribute("totalInscritos", cursos.stream().mapToLong(Curso::getInscritos).sum());
        return "cursos/lista";
    }

    @GetMapping("/nuevo")
    public String nuevo(Model model) {
        model.addAttribute("cursoForm", new CursoForm());
        prepararFormulario(model, "Crear curso", "/cursos");
        return "cursos/form";
    }

    @PostMapping
    public String crear(@Valid @ModelAttribute("cursoForm") CursoForm form, BindingResult resultado,
                        Model model, RedirectAttributes flash) {
        if (resultado.hasErrors()) {
            prepararFormulario(model, "Crear curso", "/cursos");
            return "cursos/form";
        }
        try {
            Curso creado = cursoDao.crear(form);
            flash.addFlashAttribute("exito", "Se creó el curso " + creado.getNombre() + ".");
            return "redirect:/cursos";
        } catch (ApiException e) {
            model.addAttribute("errorApi", e.getMessage());
            prepararFormulario(model, "Crear curso", "/cursos");
            return "cursos/form";
        }
    }

    @GetMapping("/{id}/editar")
    public String editar(@PathVariable Long id, Model model) {
        model.addAttribute("cursoForm", CursoForm.desde(cursoDao.buscar(id)));
        prepararFormulario(model, "Editar curso", "/cursos/" + id);
        return "cursos/form";
    }

    @PostMapping("/{id}")
    public String actualizar(@PathVariable Long id, @Valid @ModelAttribute("cursoForm") CursoForm form,
                             BindingResult resultado, Model model, RedirectAttributes flash) {
        if (resultado.hasErrors()) {
            prepararFormulario(model, "Editar curso", "/cursos/" + id);
            return "cursos/form";
        }
        try {
            cursoDao.actualizar(id, form);
            flash.addFlashAttribute("exito", "Se guardaron los cambios del curso.");
            return "redirect:/cursos";
        } catch (ApiException e) {
            model.addAttribute("errorApi", e.getMessage());
            prepararFormulario(model, "Editar curso", "/cursos/" + id);
            return "cursos/form";
        }
    }

    @PostMapping("/{id}/eliminar")
    public String eliminar(@PathVariable Long id, RedirectAttributes flash) {
        try {
            cursoDao.eliminar(id);
            flash.addFlashAttribute("exito", "Se eliminó el curso.");
        } catch (ApiException e) {
            flash.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/cursos";
    }

    /** Datos que necesita la plantilla del formulario: título y dirección a la que se envía. */
    private void prepararFormulario(Model model, String titulo, String accion) {
        model.addAttribute("titulo", titulo);
        model.addAttribute("accion", accion);
    }
}
