package pe.com.artlent.service;

import java.util.List;

import pe.com.artlent.entity.DepartamentoEntity;

public interface DepartamentoService {
	List<DepartamentoEntity> findAll();
	List<DepartamentoEntity> findAllCustom();
	
	DepartamentoEntity findById(Long id);
	DepartamentoEntity add(DepartamentoEntity obj);
	DepartamentoEntity update(DepartamentoEntity obj, Long id);
	DepartamentoEntity delete(Long id);
	DepartamentoEntity enable(Long id);
}
