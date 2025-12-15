package pe.com.artlent.service;

import java.util.List;

import pe.com.artlent.entity.ProvinciaEntity;

public interface ProvinciaService {
	List<ProvinciaEntity> findAll();
	List<ProvinciaEntity> findAllCustom();
	
	ProvinciaEntity findById(Long id);
	ProvinciaEntity add(ProvinciaEntity obj);
	ProvinciaEntity update(ProvinciaEntity obj, Long id);
	ProvinciaEntity delete(Long id);
	ProvinciaEntity enable(Long id);
}
