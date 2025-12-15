package pe.com.artlent.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import pe.com.artlent.entity.DetallePedidoEntity;
import pe.com.artlent.service.DetallePedidoService;
import pe.com.artlent.service.PedidoService;
import pe.com.artlent.service.ProductoService;

@Controller
public class DetallePedidoController {

    // =======================
    // INYECCIÓN DE DEPENDENCIAS
    // =======================
    @Autowired
    private DetallePedidoService servicio;

    @Autowired
    private PedidoService serviciopedido;

    @Autowired
    private ProductoService servicioproducto;

    // =======================
    // VISTAS
    // =======================

    // Listar detalle de pedidos
    @GetMapping("/detallepedido/listar")
    public String MostrarListarDetallePedido(Model modelo) {
        modelo.addAttribute("listadetallepedido", servicio.findAll());
        return "detallepedido/listar_detallepedido";
    }

    // Registrar detalle pedido
    @GetMapping("/detallepedido/registro")
    public String MostrarRegistrarDetallePedido(Model modelo) {
        modelo.addAttribute("listapedido", serviciopedido.findAllCustom());
        modelo.addAttribute("listaproducto", servicioproducto.findAllCustom());
        return "detallepedido/registrar_detallepedido";
    }

    // Actualizar detalle pedido
    @GetMapping("/detallepedido/actualiza/{id}")
    public String MostrarActualizarDetallePedido(Model modelo, @PathVariable Long id) {
        modelo.addAttribute("listapedido", serviciopedido.findAllCustom());
        modelo.addAttribute("listaproducto", servicioproducto.findAllCustom());
        modelo.addAttribute("listadetallepedido", servicio.findById(id));
        return "detallepedido/actualizar_detallepedido";
    }

    // =======================
    // MODELO
    // =======================

    @ModelAttribute("detallepedido")
    public DetallePedidoEntity ModeloDetallePedido() {
        return new DetallePedidoEntity();
    }

    // =======================
    // ACCIONES POST
    // =======================

    // Registrar detalle pedido
    @PostMapping("/detallepedido/registrar")
    public String RegistrarDetallePedido(
            @ModelAttribute("detallepedido") DetallePedidoEntity obj) {

        servicio.add(obj);
        return "redirect:/detallepedido/listar";
    }

    // Actualizar detalle pedido
    @PostMapping("/detallepedido/actualizar/{id}")
    public String ActualizarDetallePedido(
            @ModelAttribute("detallepedido") DetallePedidoEntity obj,
            @PathVariable Long id) {

        servicio.update(obj, id);
        return "redirect:/detallepedido/listar";
    }
}
