package pe.com.artlent.service.impl;

import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import pe.com.artlent.entity.DetallePedidoEntity;
import pe.com.artlent.repository.DetallePedidoRepository;
import pe.com.artlent.service.DetallePedidoService;

@Service
public class DetallePedidoServiceImpl implements DetallePedidoService{
	@Autowired
	private DetallePedidoRepository repositorio;
	
	@Override
	public List<DetallePedidoEntity> findAll() {
		return repositorio.findAll();
	}

	@Override
	public DetallePedidoEntity findById(Long id) {
		return repositorio.findById(id).get();
	}

	@Override
	public DetallePedidoEntity add(DetallePedidoEntity obj) {
		return repositorio.save(obj);
	}

	@Override
	public DetallePedidoEntity update(DetallePedidoEntity obj, Long id) {
		DetallePedidoEntity objtd=repositorio.findById(id).get();
		BeanUtils.copyProperties(obj, objtd);
		return repositorio.save(objtd);
	}

}
