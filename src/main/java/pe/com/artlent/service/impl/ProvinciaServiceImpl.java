package pe.com.artlent.service.impl;

import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import pe.com.artlent.entity.ProvinciaEntity;
import pe.com.artlent.repository.ProvinciaRepository;
import pe.com.artlent.service.ProvinciaService;

@Service
public class ProvinciaServiceImpl implements ProvinciaService{
	@Autowired
	private ProvinciaRepository repositorio;
	
	@Override
	public List<ProvinciaEntity> findAll() {
		return repositorio.findAll();
	}

	@Override
	public List<ProvinciaEntity> findAllCustom() {
		return repositorio.findAllCustom();
	}

	@Override
	public ProvinciaEntity findById(Long id) {
		return repositorio.findById(id).get();
	}

	@Override
	public ProvinciaEntity add(ProvinciaEntity obj) {
		return repositorio.save(obj);
	}

	@Override
	public ProvinciaEntity update(ProvinciaEntity obj, Long id) {
		ProvinciaEntity objtd=repositorio.findById(id).get();
		BeanUtils.copyProperties(obj, objtd);
		return repositorio.save(objtd);
	}

	@Override
	public ProvinciaEntity delete(Long id) {
		ProvinciaEntity objtd=repositorio.findById(id).get();
		objtd.setEstado("I");;
		return repositorio.save(objtd);
	}

	@Override
	public ProvinciaEntity enable(Long id) {
		ProvinciaEntity objtd=repositorio.findById(id).get();
		objtd.setEstado("A");
		return repositorio.save(objtd);
	}
}
