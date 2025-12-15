package pe.com.artlent.restController;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import pe.com.artlent.entity.TipoEnvioEntity;
import pe.com.artlent.service.TipoEnvioService;

@RestController
@RequestMapping("/tipoenvio")
public class TipoEnvioRestController {
	@Autowired
	private TipoEnvioService servicio;
	
	
	@GetMapping
	public List<TipoEnvioEntity> findAll(){
		return servicio.findAll();
	}
	
	@GetMapping("/custom")
	public List<TipoEnvioEntity> findAllCustom(){
		return servicio.findAllCustom();
	}
	
	@GetMapping("/{id}")
	public TipoEnvioEntity findById(@PathVariable Long id) {
		return servicio.findById(id);
	}
	

	@PostMapping
	public TipoEnvioEntity add(@RequestBody TipoEnvioEntity obj) {
		return servicio.add(obj);
	}
	

	@PutMapping("/{id}")
	public TipoEnvioEntity update(@RequestBody TipoEnvioEntity obj,@PathVariable Long id) {
		return servicio.update(obj,id);
	}


	@DeleteMapping("/{id}")
	public TipoEnvioEntity delete(@PathVariable Long id) {
		return servicio.delete(id);
	}
	
	@PutMapping("/enable/{id}")
	public TipoEnvioEntity enable(@PathVariable Long id) {
		return servicio.enable(id);
	}
}
