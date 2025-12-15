package pe.com.artlent.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import pe.com.artlent.entity.ProductoEntity;
import pe.com.artlent.service.ProductoService;


@Controller
public class ProductoController {

    // Inyección de dependencias
    @Autowired
    private ProductoService servicio;

 

    // =======================
    // VISTAS
    // =======================

    // Listar productos
    @GetMapping("/producto/listar")
    public String MostrarListarProducto(Model modelo) {
        modelo.addAttribute("listaproducto", servicio.findAllCustom());
        return "producto/listar_producto";
    }

    // Registrar producto
    @GetMapping("/producto/registro")
    public String MostrarRegistrarProducto(Model modelo) {
             return "producto/registrar_producto";
    }

    // Habilitar producto
    @GetMapping("/producto/habilita")
    public String MostrarHabilitarProducto(Model modelo) {
        modelo.addAttribute("listaproducto", servicio.findAll());
        return "producto/habilitar_producto";
    }

    // Actualizar producto
    @GetMapping("/producto/actualiza/{id}")
    public String MostrarActualizarProducto(Model modelo, @PathVariable Long id) {
        modelo.addAttribute("listaproducto", servicio.findById(id));
          return "producto/actualizar_producto";
    }

    // =======================
    // ACCIONES GET
    // =======================

    @GetMapping("/producto/eliminar/{id}")
    public String EliminarProducto(@PathVariable Long id) {
        servicio.delete(id);
        return "redirect:/producto/listar";
    }

    @GetMapping("/producto/habilitar/{id}")
    public String HabilitarProducto(@PathVariable Long id) {
        servicio.enable(id);
        return "redirect:/producto/habilita";
    }

    @GetMapping("/producto/deshabilitar/{id}")
    public String DeshabilitarProducto(@PathVariable Long id) {
        servicio.delete(id);
        return "redirect:/producto/habilita";
    }

    // =======================
    // MODELO
    // =======================

    @ModelAttribute("producto")
    public ProductoEntity ModeloProducto() {
        return new ProductoEntity();
    }

    // =======================
    // ACCIONES POST
    // =======================

    @PostMapping("/producto/registrar")
    public String RegistrarProducto(@ModelAttribute("producto") ProductoEntity obj) {
        servicio.add(obj);
        return "redirect:/producto/listar";
    }

    @PostMapping("/producto/actualizar/{id}")
    public String ActualizarProducto(@ModelAttribute("producto") ProductoEntity obj,
                                     @PathVariable Long id) {
        servicio.update(obj, id);
        return "redirect:/producto/listar";
    }
}
