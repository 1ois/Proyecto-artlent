package pe.com.artlent.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import pe.com.artlent.entity.DistritoEntity;

public interface DistritoRepository extends JpaRepository<DistritoEntity, Long>{
	@Query("select d from DistritoEntity d where d.estado = 'A' ")
	List<DistritoEntity> findAllCustom();
}

