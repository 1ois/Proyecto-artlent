package pe.com.artlent.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import pe.com.artlent.entity.TipoEnvioEntity;
import pe.com.artlent.service.TipoEnvioService;

@Controller
public class TipoEnvioController {

    // Inyección de dependencia
    @Autowired
    private TipoEnvioService servicio;

    // =========================
    // RUTAS
    // =========================

    // Listar tipo envío
    @GetMapping("/tipoenvio/listar")
    public String MostrarListarTipoEnvio(Model modelo) {
        modelo.addAttribute("listatipoenvio", servicio.findAllCustom());
        return "tipoenvio/listar_tipoenvio";
    }

    // Registrar tipo envío
    @GetMapping("/tipoenvio/registro")
    public String MostrarRegistrarTipoEnvio(Model modelo) {
        return "tipoenvio/registrar_tipoenvio";
    }

    // Habilitar tipo envío
    @GetMapping("/tipoenvio/habilita")
    public String MostrarHabilitarTipoEnvio(Model modelo) {
        modelo.addAttribute("listatipoenvio", servicio.findAll());
        return "tipoenvio/habilitar_tipoenvio";
    }

    // Actualizar tipo envío
    @GetMapping("/tipoenvio/actualiza/{id}")
    public String MostrarActualizarTipoEnvio(Model modelo, @PathVariable Long id) {
        modelo.addAttribute("listatipoenvio", servicio.findById(id));
        return "tipoenvio/actualizar_tipoenvio";
    }

    // =========================
    // ACCIONES GET
    // =========================

    // Eliminar tipo envío
    @GetMapping("/tipoenvio/eliminar/{id}")
    public String EliminarTipoEnvio(@PathVariable Long id) {
        servicio.delete(id);
        return "redirect:/tipoenvio/listar";
    }

    // Habilitar tipo envío
    @GetMapping("/tipoenvio/habilitar/{id}")
    public String HabilitarTipoEnvio(@PathVariable Long id) {
        servicio.enable(id);
        return "redirect:/tipoenvio/habilita";
    }

    // Deshabilitar tipo envío
    @GetMapping("/tipoenvio/deshabilitar/{id}")
    public String DeshabilitarTipoEnvio(@PathVariable Long id) {
        servicio.delete(id);
        return "redirect:/tipoenvio/habilita";
    }

    // =========================
    // MODELO THYMELEAF
    // =========================

    @ModelAttribute("tipoenvio")
    public TipoEnvioEntity ModeloTipoEnvio() {
        return new TipoEnvioEntity();
    }

    // =========================
    // ACCIONES POST
    // =========================

    // Registrar tipo envío
    @PostMapping("/tipoenvio/registrar")
    public String RegistrarTipoEnvio(
            @ModelAttribute("tipoenvio") TipoEnvioEntity obj) {
        servicio.add(obj);
        return "redirect:/tipoenvio/listar";
    }

    // Actualizar tipo envío
    @PostMapping("/tipoenvio/actualizar/{id}")
    public String ActualizarTipoEnvio(
            @ModelAttribute("tipoenvio") TipoEnvioEntity obj,
            @PathVariable Long id) {
        servicio.update(obj, id);
        return "redirect:/tipoenvio/listar";
    }
}
