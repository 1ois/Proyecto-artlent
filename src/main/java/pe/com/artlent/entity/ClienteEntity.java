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

@Entity(name = "ClienteEntity")
@Table(name = "Clientes")
public class ClienteEntity implements Serializable{
private static final long serialVersionUID = 1L;
	
	@Id
	@Column(name = "id_cliente")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(name = "codigo_cliente", length = 20, unique = true)
    private String codigoCliente;
	
	@Column(name = "nombres", length = 200, nullable = false)
    private String nombres;
	
	@Column(name = "apellidos", length = 200, nullable = false)
    private String apellidos;
	
	@ManyToOne
	@JoinColumn(name = "id_tipo_documento", nullable = false)
	private TipoDocumentoEntity tipodocumento;
	
	@Column(name = "numero_documento", length = 20, nullable = false, unique = true)
    private String numerodocumento;
	
	
	@Column(name = "celular", length = 20)
    private String celular;
	
	@Column(name = "email", length = 100)
    private String email;
	
	@Column(name = "direccion")
    private String direccion;
	
	@ManyToOne
	@JoinColumn(name = "id_distrito", nullable = false)
	private DistritoEntity distrito;
	
	@Column(name = "estado", nullable = false)
    private String estado;
	
	@CreationTimestamp
    @Column(name = "fecha_registro", 
            updatable = false,
            insertable = false,
            columnDefinition = "TIMESTAMP DEFAULT CURRENT_TIMESTAMP")
    private Timestamp fechaRegistro;
}
