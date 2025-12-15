package pe.com.artlent.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import pe.com.artlent.entity.ProvinciaEntity;

public interface ProvinciaRepository extends JpaRepository<ProvinciaEntity, Long>{
	@Query("select p from ProvinciaEntity p where p.estado = 'A' ")
	List<ProvinciaEntity> findAllCustom();
}
