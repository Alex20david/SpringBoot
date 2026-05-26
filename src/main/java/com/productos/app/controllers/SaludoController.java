package com.productos.app.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class SaludoController {

    @GetMapping(path="/saludo")
    public String mostrarSaludo(Model model) {
        model.addAttribute("mensaje", "¡Hola, bienvenido a Spring Boot !");
        return "saludo";
    }
}