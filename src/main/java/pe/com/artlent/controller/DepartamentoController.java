package pe.com.artlent.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import pe.com.artlent.entity.DepartamentoEntity;
import pe.com.artlent.service.DepartamentoService;

@Controller
public class DepartamentoController {

    @Autowired
    private DepartamentoService servicio;

    // Listar departamentos
    @GetMapping("/departamento/listar")
    public String MostrarListarDepartamento(Model modelo) {
        modelo.addAttribute("listadepartamento", servicio.findAllCustom());
        return "departamento/listar_departamento";
    }

    // Registrar departamento
    @GetMapping("/departamento/registro")
    public String MostrarRegistrarDepartamento(Model modelo) {
        return "departamento/registrar_departamento";
    }

    // Habilitar departamentos
    @GetMapping("/departamento/habilita")
    public String MostrarHabilitarDepartamento(Model modelo) {
        modelo.addAttribute("listadepartamento", servicio.findAll());
        return "departamento/habilitar_departamento";
    }

    // Actualizar departamento
    @GetMapping("/departamento/actualiza/{id}")
    public String MostrarActualizarDepartamento(Model modelo, @PathVariable Long id) {
        modelo.addAttribute("listadepartamento", servicio.findById(id));
        return "departamento/actualizar_departamento";
    }

    // Eliminar departamento
    @GetMapping("/departamento/eliminar/{id}")
    public String EliminarDepartamento(@PathVariable Long id) {
        servicio.delete(id);
        return "redirect:/departamento/listar";
    }

    // Habilitar departamento
    @GetMapping("/departamento/habilitar/{id}")
    public String HabilitarDepartamento(@PathVariable Long id) {
        servicio.enable(id);
        return "redirect:/departamento/habilita";
    }

    // Deshabilitar departamento
    @GetMapping("/departamento/deshabilitar/{id}")
    public String DeshabilitarDepartamento(@PathVariable Long id) {
        servicio.delete(id);
        return "redirect:/departamento/habilita";
    }

    // Modelo para Thymeleaf
    @ModelAttribute("departamento")
    public DepartamentoEntity ModeloDepartamento() {
        return new DepartamentoEntity();
    }

    // Registrar departamento POST
    @PostMapping("/departamento/registrar")
    public String RegistrarDepartamento(@ModelAttribute("departamento") DepartamentoEntity obj) {
        servicio.add(obj);
        return "redirect:/departamento/listar";
    }

    // Actualizar departamento POST
    @PostMapping("/departamento/actualizar/{id}")
    public String ActualizarDepartamento(@ModelAttribute("departamento") DepartamentoEntity obj, @PathVariable Long id) {
        servicio.update(obj, id);
        return "redirect:/departamento/listar";
    }
}
