package pe.com.artlent.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class InicioController {
	//@GetMapping -> Sirve para trabajar con rutas y algunas acciones
	//@PostMapping -> Sirve para trabajar las acciones de un boton
	
	
	// creamos una ruta para el index
	@GetMapping
	public String MostrarInicio() {
		return "index";
	}
	
	// creamos una ruta para el menu
	@GetMapping("/menuprincipal")
	public String MostrarMenuPrincipal() {
		return "menuprincipal";
	}
}
