package pe.com.artlent.service.impl;

import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import pe.com.artlent.entity.ClienteEntity;
import pe.com.artlent.repository.ClienteRepository;
import pe.com.artlent.service.ClienteService;

@Service
public class ClienteServiceImpl implements ClienteService{
	@Autowired
	private ClienteRepository repositorio;
	
	@Override
	public List<ClienteEntity> findAll() {
		return repositorio.findAll();
	}

	@Override
	public List<ClienteEntity> findAllCustom() {
		return repositorio.findAllCustom();
	}

	@Override
	public ClienteEntity findById(Long id) {
		return repositorio.findById(id).get();
	}

	@Override
	public ClienteEntity add(ClienteEntity obj) {
		return repositorio.save(obj);
	}

	@Override
	public ClienteEntity update(ClienteEntity obj, Long id) {
		ClienteEntity objtd=repositorio.findById(id).get();
		BeanUtils.copyProperties(obj, objtd);
		return repositorio.save(objtd);
	}

	@Override
	public ClienteEntity delete(Long id) {
		ClienteEntity objtd=repositorio.findById(id).get();
		objtd.setEstado("I");;
		return repositorio.save(objtd);
	}

	@Override
	public ClienteEntity enable(Long id) {
		ClienteEntity objtd=repositorio.findById(id).get();
		objtd.setEstado("A");
		return repositorio.save(objtd);
	}
	/*@Override
	public ClienteEntity login(String email, String numeroDocumento) {
	    return repositorio.findByEmail(email)
	            .filter(u -> u.getNumerodocumento().equals(numeroDocumento) && u.isEstado())
	            .orElse(null); // Devuelve null si no coincide o está deshabilitado
	}*/

}
