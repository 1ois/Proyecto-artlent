package pe.com.artlent.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import pe.com.artlent.entity.DistritoEntity;
import pe.com.artlent.service.DistritoService;
import pe.com.artlent.service.ProvinciaService;



@Controller
public class DistritoController {
	// Inyección de dependencia
		@Autowired
		private DistritoService servicio;
		@Autowired
		private ProvinciaService servicioprovincia;
		
		// rutas
		// creamos una ruta para listar distrito
		@GetMapping("/distrito/listar")
		public String MostrarListarDistrito(Model modelo) {
			modelo.addAttribute("listadistrito", servicio.findAllCustom());
			return "distrito/listar_distrito";
		}
		
		// creamos una ruta para registrar distrito
		@GetMapping("/distrito/registro")
		public String MostrarRegistrarDistrito(Model modelo)
		{
			modelo.addAttribute("listarprovincia",servicioprovincia.findAll());
			return "distrito/registrar_distrito";
		}
		
		// creamos una ruta para habilitar distrito
		@GetMapping("/distrito/habilita")
		public String MostrarHabilitarDistrito(Model modelo) {
			modelo.addAttribute("listadistrito", servicio.findAll());
			
			return "distrito/habilitar_distrito";
		}
		
		// creamos una ruta para actualizar distrito
		@GetMapping("/distrito/actualiza/{id}")
		public String MostrarActualizarDistrito(Model modelo, @PathVariable Long id) {
			modelo.addAttribute("listadistrito", servicio.findById(id));
			modelo.addAttribute("listaprovincia",servicioprovincia.findAll());
			
			return "distrito/actualizar_distrito";
		}
		
		// acciones GET
		@GetMapping("/distrito/eliminar/{id}")
		public String EliminarDistrito(@PathVariable Long id) {
			servicio.delete(id);
			return "redirect:/distrito/listar";
		}
		
		@GetMapping("/distrito/habilitar/{id}")
		public String HabilitarDistrito(@PathVariable Long id) {
			servicio.enable(id);
			return "redirect:/distrito/habilita";
		}
		
		@GetMapping("/distrito/deshabilitar/{id}")
		public String DeshabilitarDistrito(@PathVariable Long id) {
			servicio.delete(id);
			return "redirect:/distrito/habilita";
		}
		
		// modelo para el manejo de la información de datos
		@ModelAttribute("distrito")
		public DistritoEntity ModeloDistrito() {
			return new DistritoEntity();
		}
		
		// acciones
		@PostMapping("/distrito/registrar")
		public String RegistrarDistrito(@ModelAttribute("distrito") DistritoEntity obj) {
			servicio.add(obj);
			return "redirect:/distrito/listar";
		}
		
		@PostMapping("/distrito/actualizar/{id}")
		public String ActualizarDistrito(@ModelAttribute("distrito") DistritoEntity obj, @PathVariable Long id) {
			servicio.update(obj, id);
			return "redirect:/distrito/listar";
		}
}
