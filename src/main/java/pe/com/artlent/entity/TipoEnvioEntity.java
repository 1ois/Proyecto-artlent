package pe.com.artlent.entity;

import java.io.Serializable;
import java.math.BigDecimal;
import java.sql.Timestamp;

import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder

@Entity(name = "TipoEnvioEntity")
@Table(name = "Tipo_Envio")
public class TipoEnvioEntity implements Serializable{
	private static final long serialVersionUID = 1L;
	
	@Id
	@Column(name = "id_tipo_envio")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(name = "nombre", length = 50, nullable = false, unique = true)
    private String nombre;
	
	@Column(name = "costo_base", precision = 10, scale = 2)
    private BigDecimal costoBase;
	
	@Column(name = "tiempo_promedio_dias")
    private Integer tiempoPromedioDias;
	
	@Column(name = "estado", length = 1)
    private String estado;
	
	@CreationTimestamp
    @Column(name = "fecha_creacion", 
            updatable = false,
            insertable = false,
            columnDefinition = "TIMESTAMP DEFAULT CURRENT_TIMESTAMP")
    private Timestamp fechaCreacion;
}
