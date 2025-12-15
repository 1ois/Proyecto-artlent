package pe.com.artlent.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import pe.com.artlent.entity.PedidoEntity;
import pe.com.artlent.service.ClienteService;
import pe.com.artlent.service.DistritoService;
import pe.com.artlent.service.PedidoService;
import pe.com.artlent.service.TipoEnvioService;

@Controller
public class PedidoController {

    // =======================
    // INYECCIÓN DE DEPENDENCIAS
    // =======================
    @Autowired
    private PedidoService servicio;
    @Autowired
    private ClienteService serviciocliente;
    @Autowired
    private DistritoService serviciodistrito;
    @Autowired
    private TipoEnvioService serviciotipoenvio;
    // =======================
    // VISTAS
    // =======================

    // Listar pedidos
    @GetMapping("/pedido/listar")
    public String MostrarListarPedido(Model modelo) {
        modelo.addAttribute("listapedido", servicio.findAllCustom());
        return "pedido/listar_pedido";
    }

    // Registrar pedido
    @GetMapping("/pedido/registro")
    public String MostrarRegistrarPedido(Model modelo) {
    	modelo.addAttribute("listacliente",serviciocliente.findAllCustom());
    	modelo.addAttribute("listadistrito",serviciodistrito.findAllCustom());
    	modelo.addAttribute("listatipoenvio",serviciotipoenvio.findAllCustom());
        
    	return "pedido/registrar_pedido";
    }

    // Habilitar pedido
    @GetMapping("/pedido/habilita")
    public String MostrarHabilitarPeido(Model modelo) {
        modelo.addAttribute("listapedido", servicio.findAll());
        return "pedido/habilitar_pedido";
    }


    // Actualizar pedido
    @GetMapping("/pedido/actualiza/{id}")
    public String MostrarActualizarPedido(Model modelo, @PathVariable Long id) {
    	modelo.addAttribute("listacliente",serviciocliente.findAllCustom());
    	modelo.addAttribute("listadistrito",serviciodistrito.findAllCustom());
    	modelo.addAttribute("listatipoenvio",serviciotipoenvio.findAllCustom());
       
    	modelo.addAttribute("listapedido", servicio.findById(id));
        return "pedido/actualizar_pedido";
    }

    // =======================

    @GetMapping("/pedido/eliminar/{id}")
    public String EliminarPedido(@PathVariable Long id) {
        servicio.cancel(id);
        return "redirect:/pedido/listar";
    }

    @GetMapping("/pedido/habilitar/{id}")
    public String HabilitarPedidoo(@PathVariable Long id) {
        servicio.sent(id);
        return "redirect:/pedido/habilita";
    }

    @GetMapping("/pedido/deshabilitar/{id}")
    public String DeshabilitarPedido(@PathVariable Long id) {
        servicio.cancel(id);
        return "redirect:/pedido/habilita";
    }
    
    // =======================
    // MODELO
    // =======================

    @ModelAttribute("pedido")
    public PedidoEntity ModeloPedido() {
        return new PedidoEntity();
    }

    // =======================
    // ACCIONES POST
    // =======================

    // Registrar pedido
    @PostMapping("/pedido/registrar")
    public String RegistrarPedido(@ModelAttribute("pedido") PedidoEntity obj) {
        servicio.add(obj);
        return "redirect:/pedido/listar";
    }

    // Actualizar pedido
    @PostMapping("/pedido/actualizar/{id}")
    public String ActualizarPedido(@ModelAttribute("pedido") PedidoEntity obj,
                                   @PathVariable Long id) {
        servicio.update(obj, id);
        return "redirect:/pedido/listar";
    }
}
