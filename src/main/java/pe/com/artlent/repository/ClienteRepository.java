package pe.com.artlent.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import pe.com.artlent.entity.ClienteEntity;

public interface ClienteRepository extends JpaRepository<ClienteEntity, Long>{
	Optional<ClienteEntity> findByEmail(String email);
	@Query("select c from ClienteEntity c where c.estado = 'A' ")
	List<ClienteEntity> findAllCustom();
	
}