package com.productos.app.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class MyController1 {
	@GetMapping("\saludo")
	
	public String holamundo() {
		return "{\"mensaje\": \"hola desde Spring Boot!\"}";
	}
}
