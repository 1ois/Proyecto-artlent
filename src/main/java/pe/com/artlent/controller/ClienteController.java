package pe.com.artlent.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import pe.com.artlent.entity.ClienteEntity;
import pe.com.artlent.service.ClienteService;
import pe.com.artlent.service.DistritoService;
import pe.com.artlent.service.TipoDocumentoService;
 
@Controller
public class ClienteController {
	@Autowired
	private ClienteService servicio;
	@Autowired
	private TipoDocumentoService serviciotipodocu;
	@Autowired
	private DistritoService serviciodistrito;
	
	@GetMapping("cliente/listar")
	public String MostrarListarCLiente(Model modelo) {
		modelo.addAttribute("listarcliente",servicio.findAllCustom());
		return  "cliente/listar_cliente";
	}
	// creamos una ruta para registrar cliente
	@GetMapping("cliente/registro")
	public String MostrarRegistrarCliente(Model modelo) {
		modelo.addAttribute("listartipodocu",serviciotipodocu.findAllCustom());
		 modelo.addAttribute("listardistrito",serviciodistrito.findAllCustom());
		return "cliente/registrar_cliente";
	}
	
	//creamos uan ruta para actualizar cliente
	 @GetMapping("/cliente/actualizar/{id}")
	public String MostrarActualizarCliente(Model modelo,@PathVariable Long id ) {
		
		 modelo.addAttribute("listartipodocu",serviciotipodocu.findAllCustom());
		 modelo.addAttribute("listardistrito",serviciodistrito.findAllCustom());
		 modelo.addAttribute("listarcliente",servicio.findById(id));
		 return "cliente/actualizar_cliente";
		 
	 }
	 
		// acciones GET
		@GetMapping("/cliente/eliminar/{id}")
		public String EliminarCliente(@PathVariable Long id) {
			servicio.delete(id);
			return "redirect:/cliente/listar";
		}
	 //creamos una ruta para habilitar cliente
	 @GetMapping("/cliente/habilita")
	 public String MostrarHabilitarCliente(Model modelo) {
		 modelo.addAttribute("listarcliente",servicio.findAll());
		 return "cliente/habilitar_cliente";
	 }
	 //acciones dentro de la vista habilitar
	 @GetMapping("/cliente/habilitar/{id}")
	 public String HabilitarCliente(@PathVariable Long id) {
		 servicio.enable(id);
		 return "redirect:/cliente/habilita";
	 }
	 @GetMapping("/cliente/deshabilitar/{id}")
		 public String DeshabilitarCliente(@PathVariable Long id) {
			 servicio.delete(id);
			 return "redirect:/cliente/habilita";
		 }
	 
	
	
		// modelo para el manejo de la información de datos
	
	@ModelAttribute("cliente")
	public ClienteEntity ModeloCliente() {
		return new ClienteEntity();
	}
	//acciones
	@PostMapping("/cliente/registrar")
	public String RegistrarCliente(@ModelAttribute("cliente") ClienteEntity obj) {
		servicio.add(obj);
		return "redirect:/cliente/listar";
	}
	@PostMapping("/cliente/actualizar/{id}")
	public String ActualizarCliente(@ModelAttribute("cliente") ClienteEntity obj, @PathVariable Long id) {
		servicio.update(obj, id);
		return "redirect:/cliente/listar";
	}
	
	
}
