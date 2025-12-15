package pe.com.artlent.entity;

import java.io.Serializable;
import java.math.BigDecimal;
import java.sql.Timestamp;
import java.time.LocalDate;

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

@Entity(name = "PedidoEntity")
@Table(name = "Pedidos")
public class PedidoEntity implements Serializable{
private static final long serialVersionUID = 1L;
	
	@Id
	@Column(name = "id_pedido")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(name = "codigo_pedido", length = 20, unique = true, nullable = false)
    private String codigoPedido;
	
	@Column(name = "fecha_pedido", nullable = false)
    private LocalDate fechaPedido;
	
	@ManyToOne
    @JoinColumn(name = "id_cliente", nullable = false)
    private ClienteEntity cliente;
	
	@Column(name = "direccion_entrega")
    private String direccionEntrega;
	
	@ManyToOne
	@JoinColumn(name = "id_distrito_envio", nullable = false)
	private DistritoEntity distrito;
	
	@ManyToOne
	@JoinColumn(name = "id_tipo_envio", nullable = false)
	private TipoEnvioEntity tipoEnvio;
	
	@Column(name = "observaciones")
    private String observaciones;
	
	@Column(name = "estado_entrega", length = 2)
    private String estadoEntrega;
	
	@Column(name = "fecha_entrega")
    private LocalDate fechaEntrega;
	
	@Column(name = "subtotal", precision = 10, scale = 2)
    private BigDecimal subtotal;

    @Column(name = "costo_envio", precision = 10, scale = 2)
    private BigDecimal costoEnvio;
    
    @Column(name = "total", precision = 10, scale = 2)
    private BigDecimal total ;
    
    @CreationTimestamp
    @Column(name = "fecha_creacion", 
            updatable = false,
            insertable = false,
            columnDefinition = "TIMESTAMP DEFAULT CURRENT_TIMESTAMP")
    private Timestamp fechaCreacion;
}
