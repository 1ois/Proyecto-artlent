package pe.com.artlent.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import pe.com.artlent.entity.ProvinciaEntity;
import pe.com.artlent.service.DepartamentoService;
import pe.com.artlent.service.ProvinciaService;

@Controller
public class ProvinciaController {

    @Autowired
    private ProvinciaService servicio;

    @Autowired
    private DepartamentoService serviciodepart;

    // Listar provincias
    @GetMapping("/provincia/listar")
    public String MostrarListarProvincia(Model modelo) {
        modelo.addAttribute("listaprovincia", servicio.findAllCustom());
        return "provincia/listar_provincia";
    }

    // Registrar provincia
    @GetMapping("/provincia/registro")
    public String MostrarRegistrarProvincia(Model modelo) {
        modelo.addAttribute("listadepartamento", serviciodepart.findAllCustom());
        return "provincia/registrar_provincia";
    }

    // Habilitar provincias
    @GetMapping("/provincia/habilita")
    public String MostrarHabilitarProvincia(Model modelo) {
        modelo.addAttribute("listaprovincia", servicio.findAll());
        return "provincia/habilitar_provincia";
    }

    // Actualizar provincia
    @GetMapping("/provincia/actualiza/{id}")
    public String MostrarActualizarProvincia(Model modelo, @PathVariable Long id) {
        modelo.addAttribute("listaprovincia", servicio.findById(id));
        modelo.addAttribute("listadepartamento", serviciodepart.findAllCustom());
        return "provincia/actualizar_provincia";
    }

    // Eliminar provincia
    @GetMapping("/provincia/eliminar/{id}")
    public String EliminarProvincia(@PathVariable Long id) {
        servicio.delete(id);
        return "redirect:/provincia/listar";
    }

    // Habilitar provincia
    @GetMapping("/provincia/habilitar/{id}")
    public String HabilitarProvincia(@PathVariable Long id) {
        servicio.enable(id);
        return "redirect:/provincia/habilita";
    }

    // Deshabilitar provincia
    @GetMapping("/provincia/deshabilitar/{id}")
    public String DeshabilitarProvincia(@PathVariable Long id) {
        servicio.delete(id);
        return "redirect:/provincia/habilita";
    }

    // Modelo para Thymeleaf
    @ModelAttribute("provincia")
    public ProvinciaEntity ModeloProvincia() {
        return new ProvinciaEntity();
    }

    // Registrar provincia POST
    @PostMapping("/provincia/registrar")
    public String RegistrarProvincia(@ModelAttribute("provincia") ProvinciaEntity obj) {
        servicio.add(obj);
        return "redirect:/provincia/listar";
    }

    // Actualizar provincia POST
    @PostMapping("/provincia/actualizar/{id}")
    public String ActualizarProvincia(@ModelAttribute("provincia") ProvinciaEntity obj, @PathVariable Long id) {
        servicio.update(obj, id);
        return "redirect:/provincia/listar";
    }
}
