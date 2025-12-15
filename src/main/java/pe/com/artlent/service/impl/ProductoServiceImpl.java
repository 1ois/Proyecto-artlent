package pe.com.artlent.service.impl;

import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import pe.com.artlent.entity.ProductoEntity;
import pe.com.artlent.repository.ProductoRepository;
import pe.com.artlent.service.ProductoService;

@Service
public class ProductoServiceImpl implements ProductoService{
	@Autowired
	private ProductoRepository repositorio;
	
	@Override
	public List<ProductoEntity> findAll() {
		return repositorio.findAll();
	}

	@Override
	public List<ProductoEntity> findAllCustom() {
		return repositorio.findAllCustom();
	}

	@Override
	public ProductoEntity findById(Long id) {
		return repositorio.findById(id).get();
	}

	@Override
	public ProductoEntity add(ProductoEntity obj) {
		return repositorio.save(obj);
	}

	@Override
	public ProductoEntity update(ProductoEntity obj, Long id) {
		ProductoEntity objtd=repositorio.findById(id).get();
		BeanUtils.copyProperties(obj, objtd);
		return repositorio.save(objtd);
	}

	@Override
	public ProductoEntity delete(Long id) {
		ProductoEntity objtd=repositorio.findById(id).get();
		objtd.setEstado("I");;
		return repositorio.save(objtd);
	}

	@Override
	public ProductoEntity enable(Long id) {
		ProductoEntity objtd=repositorio.findById(id).get();
		objtd.setEstado("A");
		return repositorio.save(objtd);
	}
}
