package pe.com.artlent.service.impl;

import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import pe.com.artlent.entity.DepartamentoEntity;
import pe.com.artlent.repository.DepartamentoRepository;
import pe.com.artlent.service.DepartamentoService;

@Service
public class DepartamentoServiceImpl implements DepartamentoService {
	@Autowired
	private DepartamentoRepository repositorio;
	
	@Override
	public List<DepartamentoEntity> findAll() {
		return repositorio.findAll();
	}

	@Override
	public List<DepartamentoEntity> findAllCustom() {
		return repositorio.findAllCustom();
	}

	@Override
	public DepartamentoEntity findById(Long id) {
		return repositorio.findById(id).get();
	}

	@Override
	public DepartamentoEntity add(DepartamentoEntity obj) {
		return repositorio.save(obj);
	}

	@Override
	public DepartamentoEntity update(DepartamentoEntity obj, Long id) {
		DepartamentoEntity objtd=repositorio.findById(id).get();
		BeanUtils.copyProperties(obj, objtd);
		return repositorio.save(objtd);
	}

	@Override
	public DepartamentoEntity delete(Long id) {
		DepartamentoEntity objtd=repositorio.findById(id).get();
		objtd.setEstado("I");;
		return repositorio.save(objtd);
	}

	@Override
	public DepartamentoEntity enable(Long id) {
		DepartamentoEntity objtd=repositorio.findById(id).get();
		objtd.setEstado("A");
		return repositorio.save(objtd);
	}
}
