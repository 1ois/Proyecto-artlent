package pe.com.artlent.entity;

import java.io.Serializable;
import java.sql.Timestamp;

import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder

@Entity(name = "DistritoEntity")
@Table(name = "Distritos")
public class DistritoEntity implements Serializable{
private static final long serialVersionUID = 1L;
	
	@Id
	@Column(name = "id_distrito")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(name = "nombre", length = 100, nullable = false, unique = true)
    private String nombre;
	
	@ManyToOne
	@JoinColumn(name = "id_provincia", nullable = false)
	private ProvinciaEntity provincia;
	
	@Column(name = "estado", length = 1)
    private String estado;
	
	@CreationTimestamp
    @Column(name = "fecha_creacion", 
            updatable = false,
            insertable = false,
            columnDefinition = "TIMESTAMP DEFAULT CURRENT_TIMESTAMP")
    private Timestamp fechaCreacion;
}
