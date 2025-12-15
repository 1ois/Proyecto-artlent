package pe.com.artlent.restController;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import pe.com.artlent.entity.DetallePedidoEntity;
import pe.com.artlent.service.DetallePedidoService;

@RestController
@RequestMapping("/detallepedido")
public class DetallePedidoRestController {
	@Autowired
	private DetallePedidoService servicio;
	
	
	@GetMapping
	public List<DetallePedidoEntity> findAll(){
		return servicio.findAll();
	}
	
	
	@GetMapping("/{id}")
	public DetallePedidoEntity findById(@PathVariable Long id) {
		return servicio.findById(id);
	}
	

	@PostMapping
	public DetallePedidoEntity add(@RequestBody DetallePedidoEntity obj) {
		return servicio.add(obj);
	}
	

	@PutMapping("/{id}")
	public DetallePedidoEntity update(@RequestBody DetallePedidoEntity obj,@PathVariable Long id) {
		return servicio.update(obj,id);
	}

}
