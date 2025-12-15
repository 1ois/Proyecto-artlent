package pe.com.artlent.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import pe.com.artlent.entity.TipoEnvioEntity;


public interface TipoEnvioRespository extends JpaRepository<TipoEnvioEntity, Long>{
	@Query("select te from TipoEnvioEntity te where te.estado = 'A' ")
	List<TipoEnvioEntity> findAllCustom();

}
