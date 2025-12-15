package pe.com.artlent.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import pe.com.artlent.entity.TipoDocumentoEntity;
import pe.com.artlent.service.TipoDocumentoService;

@Controller
public class TipoDocumentoController {

    // Inyección de dependencia
    @Autowired
    private TipoDocumentoService servicio;

    // =========================
    // RUTAS
    // =========================

    // Listar tipo documento
    @GetMapping("/tipodocumento/listar")
    public String MostrarListarTipoDocumento(Model modelo) {
        modelo.addAttribute("listatipodocumento", servicio.findAllCustom());
        return "tipodocumento/listar_tipodocumento";
    }

    // Registrar tipo documento
    @GetMapping("/tipodocumento/registro")
    public String MostrarRegistrarTipoDocumento(Model modelo) {
        return "tipodocumento/registrar_tipodocumento";
    }

    // Habilitar tipo documento
    @GetMapping("/tipodocumento/habilita")
    public String MostrarHabilitarTipoDocumento(Model modelo) {
        modelo.addAttribute("listatipodocumento", servicio.findAll());
        return "tipodocumento/habilitar_tipodocumento";
    }

    // Actualizar tipo documento
    @GetMapping("/tipodocumento/actualiza/{id}")
    public String MostrarActualizarTipoDocumento(Model modelo, @PathVariable Long id) {
        modelo.addAttribute("listatipodocumento", servicio.findById(id));
        return "tipodocumento/actualizar_tipodocumento";
    }

    // =========================
    // ACCIONES GET
    // =========================

    // Eliminar tipo documento
    @GetMapping("/tipodocumento/eliminar/{id}")
    public String EliminarTipoDocumento(@PathVariable Long id) {
        servicio.delete(id);
        return "redirect:/tipodocumento/listar";
    }

    // Habilitar tipo documento
    @GetMapping("/tipodocumento/habilitar/{id}")
    public String HabilitarTipoDocumento(@PathVariable Long id) {
        servicio.enable(id);
        return "redirect:/tipodocumento/habilita";
    }

    // Deshabilitar tipo documento
    @GetMapping("/tipodocumento/deshabilitar/{id}")
    public String DeshabilitarTipoDocumento(@PathVariable Long id) {
        servicio.delete(id);
        return "redirect:/tipodocumento/habilita";
    }

    // =========================
    // MODELO THYMELEAF
    // =========================

    @ModelAttribute("tipodocumento")
    public TipoDocumentoEntity ModeloTipoDocumento() {
        return new TipoDocumentoEntity();
    }

    // =========================
    // ACCIONES POST
    // =========================

    // Registrar tipo documento
    @PostMapping("/tipodocumento/registrar")
    public String RegistrarTipoDocumento(
            @ModelAttribute("tipodocumento") TipoDocumentoEntity obj) {
        servicio.add(obj);
        return "redirect:/tipodocumento/listar";
    }

    // Actualizar tipo documento
    @PostMapping("/tipodocumento/actualizar/{id}")
    public String ActualizarTipoDocumento(
            @ModelAttribute("tipodocumento") TipoDocumentoEntity obj,
            @PathVariable Long id) {
        servicio.update(obj, id);
        return "redirect:/tipodocumento/listar";
    }
}

