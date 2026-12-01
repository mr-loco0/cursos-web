package com.example.cursosweb.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

/** La página de inicio es la lista de cursos. */
@Controller
public class InicioController {

    @GetMapping("/")
    public String inicio() {
        return "redirect:/cursos";
    }
}
