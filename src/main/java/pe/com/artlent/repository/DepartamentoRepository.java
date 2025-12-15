package pe.com.artlent.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import pe.com.artlent.entity.DepartamentoEntity;

public interface DepartamentoRepository extends JpaRepository<DepartamentoEntity, Long>{
	@Query("select d from DepartamentoEntity d where d.estado = 'A' ")
	List<DepartamentoEntity> findAllCustom();
}
