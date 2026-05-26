package com.productos.app.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import com.productos.app.models.usuario;

@Controller
public class UsuarioController {

    @GetMapping(path="/gestionUsuarios")
    public String gestionUsuarios(Model model) {
        
        usuario Usuario = new usuario(1, 2, 1, "Luis Teran", "1714032587", "lteran@ejemplo.com", "clave123");
        
        model.addAttribute("Usuario", Usuario);
        
        return "gestionUsuarios";
    }
}