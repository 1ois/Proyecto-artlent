package pe.com.artlent.service;

import java.util.List;

import pe.com.artlent.entity.DetallePedidoEntity;

public interface DetallePedidoService {
	List<DetallePedidoEntity> findAll();
	DetallePedidoEntity findById(Long id);
	DetallePedidoEntity add(DetallePedidoEntity obj);
	DetallePedidoEntity update(DetallePedidoEntity obj, Long id);
}
