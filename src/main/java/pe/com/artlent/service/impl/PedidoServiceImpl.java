package pe.com.artlent.service.impl;

import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import pe.com.artlent.entity.PedidoEntity;
import pe.com.artlent.repository.PedidoRepository;
import pe.com.artlent.service.PedidoService;

@Service
public class PedidoServiceImpl implements PedidoService{
	@Autowired
	private PedidoRepository repositorio;
	
	@Override
	public List<PedidoEntity> findAll() {
		return repositorio.findAll();
	}

	@Override
	public List<PedidoEntity> findAllCustom() {
		return repositorio.findAllCustom();
	}

	@Override
	public PedidoEntity findById(Long id) {
		return repositorio.findById(id).get();
	}

	@Override
	public PedidoEntity add(PedidoEntity obj) {
		return repositorio.save(obj);
	}

	@Override
	public PedidoEntity update(PedidoEntity obj, Long id) {
		PedidoEntity objtd=repositorio.findById(id).get();
		BeanUtils.copyProperties(obj, objtd);
		return repositorio.save(objtd);
	}

	@Override
	public PedidoEntity sent(Long id) {
		PedidoEntity objtd=repositorio.findById(id).get();
		objtd.setEstadoEntrega("EN");;
		return repositorio.save(objtd);
	}

	@Override
	public PedidoEntity cancel(Long id) {
		PedidoEntity objtd=repositorio.findById(id).get();
		objtd.setEstadoEntrega("PE");
		return repositorio.save(objtd);
	}
}
