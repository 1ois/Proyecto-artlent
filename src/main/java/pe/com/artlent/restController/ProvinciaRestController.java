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

import pe.com.artlent.entity.ProvinciaEntity;
import pe.com.artlent.service.ProvinciaService;

@RestController
@RequestMapping("/provincia")
public class ProvinciaRestController {
	@Autowired
	private ProvinciaService servicio;
	
	
	@GetMapping
	public List<ProvinciaEntity> findAll(){
		return servicio.findAll();
	}
	
	@GetMapping("/custom")
	public List<ProvinciaEntity> findAllCustom(){
		return servicio.findAllCustom();
	}
	
	@GetMapping("/{id}")
	public ProvinciaEntity findById(@PathVariable Long id) {
		return servicio.findById(id);
	}
	

	@PostMapping
	public ProvinciaEntity add(@RequestBody ProvinciaEntity obj) {
		return servicio.add(obj);
	}
	

	@PutMapping("/{id}")
	public ProvinciaEntity update(@RequestBody ProvinciaEntity obj,@PathVariable Long id) {
		return servicio.update(obj,id);
	}


	@DeleteMapping("/{id}")
	public ProvinciaEntity delete(@PathVariable Long id) {
		return servicio.delete(id);
	}
	
	@PutMapping("/enable/{id}")
	public ProvinciaEntity enable(@PathVariable Long id) {
		return servicio.enable(id);
	}
}
