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

import pe.com.artlent.entity.DepartamentoEntity;
import pe.com.artlent.service.DepartamentoService;

@RestController
@RequestMapping("/departamento")
public class DepartamentoRestController {
	@Autowired
	private DepartamentoService servicio;
	
	
	@GetMapping
	public List<DepartamentoEntity> findAll(){
		return servicio.findAll();
	}
	
	@GetMapping("/custom")
	public List<DepartamentoEntity> findAllCustom(){
		return servicio.findAllCustom();
	}
	
	@GetMapping("/{id}")
	public DepartamentoEntity findById(@PathVariable Long id) {
		return servicio.findById(id);
	}
	

	@PostMapping
	public DepartamentoEntity add(@RequestBody DepartamentoEntity obj) {
		return servicio.add(obj);
	}
	

	@PutMapping("/{id}")
	public DepartamentoEntity update(@RequestBody DepartamentoEntity obj,@PathVariable Long id) {
		return servicio.update(obj,id);
	}


	@DeleteMapping("/{id}")
	public DepartamentoEntity delete(@PathVariable Long id) {
		return servicio.delete(id);
	}
	
	@PutMapping("/enable/{id}")
	public DepartamentoEntity enable(@PathVariable Long id) {
		return servicio.enable(id);
	}
}
