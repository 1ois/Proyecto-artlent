package pe.com.artlent.service.impl;

import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import pe.com.artlent.entity.TipoEnvioEntity;
import pe.com.artlent.repository.TipoEnvioRespository;
import pe.com.artlent.service.TipoEnvioService;

@Service
public class TipoEnvioServiceImpl implements TipoEnvioService{
	@Autowired
	private TipoEnvioRespository repositorio;
	
	@Override
	public List<TipoEnvioEntity> findAll() {
		return repositorio.findAll();
	}

	@Override
	public List<TipoEnvioEntity> findAllCustom() {
		return repositorio.findAllCustom();
	}

	@Override
	public TipoEnvioEntity findById(Long id) {
		return repositorio.findById(id).get();
	}

	@Override
	public TipoEnvioEntity add(TipoEnvioEntity obj) {
		return repositorio.save(obj);
	}

	@Override
	public TipoEnvioEntity update(TipoEnvioEntity obj, Long id) {
		TipoEnvioEntity objtd=repositorio.findById(id).get();
		BeanUtils.copyProperties(obj, objtd);
		return repositorio.save(objtd);
	}

	@Override
	public TipoEnvioEntity delete(Long id) {
		TipoEnvioEntity objtd=repositorio.findById(id).get();
		objtd.setEstado("I");;
		return repositorio.save(objtd);
	}

	@Override
	public TipoEnvioEntity enable(Long id) {
		TipoEnvioEntity objtd=repositorio.findById(id).get();
		objtd.setEstado("A");
		return repositorio.save(objtd);
	}
}
