package com.registro.personal.controlador;

import com.registro.personal.model.Persona;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class PersonaControlador {

    @GetMapping("/")
    public String mostrarFormulario(Model model) {

        model.addAttribute("persona", new Persona());

        return "index";
    }

    @PostMapping("/registrar")
    public String registrarPersona(
            @Valid Persona persona,
            BindingResult resultado,
            Model model) {

        if (resultado.hasErrors()) {

            model.addAttribute("errors", resultado.getAllErrors());

            return "registro_fallido";
        }

        model.addAttribute("persona", persona);

        return "registro_exitoso";
    }
}