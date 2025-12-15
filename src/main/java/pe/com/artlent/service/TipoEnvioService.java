package pe.com.artlent.service;

import java.util.List;

import pe.com.artlent.entity.TipoEnvioEntity;

public interface TipoEnvioService {
	List<TipoEnvioEntity> findAll();
	List<TipoEnvioEntity> findAllCustom();
	
	TipoEnvioEntity findById(Long id);
	TipoEnvioEntity add(TipoEnvioEntity obj);
	TipoEnvioEntity update(TipoEnvioEntity obj, Long id);
	TipoEnvioEntity delete(Long id);
	TipoEnvioEntity enable(Long id);
}
