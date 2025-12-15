package pe.com.artlent.service.impl;

import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import pe.com.artlent.entity.DistritoEntity;
import pe.com.artlent.repository.DistritoRepository;
import pe.com.artlent.service.DistritoService;

@Service
public class DistritoServiceImpl implements DistritoService {
	@Autowired
	private DistritoRepository repositorio;
	
	@Override
	public List<DistritoEntity> findAll() {
		return repositorio.findAll();
	}

	@Override
	public List<DistritoEntity> findAllCustom() {
		return repositorio.findAllCustom();
	}

	@Override
	public DistritoEntity findById(Long id) {
		return repositorio.findById(id).get();
	}

	@Override
	public DistritoEntity add(DistritoEntity obj) {
		return repositorio.save(obj);
	}

	@Override
	public DistritoEntity update(DistritoEntity obj, Long id) {
		DistritoEntity objtd=repositorio.findById(id).get();
		BeanUtils.copyProperties(obj, objtd);
		return repositorio.save(objtd);
	}

	@Override
	public DistritoEntity delete(Long id) {
		DistritoEntity objtd=repositorio.findById(id).get();
		objtd.setEstado("I");;
		return repositorio.save(objtd);
	}

	@Override
	public DistritoEntity enable(Long id) {
		DistritoEntity objtd=repositorio.findById(id).get();
		objtd.setEstado("A");
		return repositorio.save(objtd);
	}
}
