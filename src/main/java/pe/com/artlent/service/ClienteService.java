package pe.com.artlent.service;

import java.util.List;

import pe.com.artlent.entity.ClienteEntity;

public interface ClienteService {
	List<ClienteEntity> findAll();
	List<ClienteEntity> findAllCustom();
	
	//ClienteEntity login(String email, String numerodocumento);
	ClienteEntity findById(Long id);
	ClienteEntity add(ClienteEntity obj);
	ClienteEntity update(ClienteEntity obj, Long id);
	ClienteEntity delete(Long id);
	ClienteEntity enable(Long id);
}
