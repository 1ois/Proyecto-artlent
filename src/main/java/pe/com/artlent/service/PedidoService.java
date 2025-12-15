package pe.com.artlent.service;

import java.util.List;

import pe.com.artlent.entity.PedidoEntity;

public interface PedidoService {
	List<PedidoEntity> findAll();
	List<PedidoEntity> findAllCustom();
	
	PedidoEntity findById(Long id);
	PedidoEntity add(PedidoEntity obj);
	PedidoEntity update(PedidoEntity obj, Long id);
	PedidoEntity sent(Long id);
	PedidoEntity cancel(Long id);
}
