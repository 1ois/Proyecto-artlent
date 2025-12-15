package pe.com.artlent.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import pe.com.artlent.entity.PedidoEntity;

public interface PedidoRepository extends JpaRepository<PedidoEntity, Long>{
	@Query("select p from PedidoEntity p where p.estadoEntrega IN ('PE','EN') ")
	List<PedidoEntity> findAllCustom();
}
