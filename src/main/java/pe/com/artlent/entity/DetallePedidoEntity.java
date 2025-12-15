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

@Entity(name = "DetallePedidoEntity")
@Table(name = "Detalle_Pedido")
public class DetallePedidoEntity implements Serializable{
	private static final long serialVersionUID = 1L;
	
	@Id
	@Column(name = "id_detalle")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@ManyToOne
	@JoinColumn(name = "id_pedido", nullable = false)
	private PedidoEntity pedido;
	
	@ManyToOne
	@JoinColumn(name = "id_producto", nullable = false)
	private ProductoEntity producto;
	
	@Column(name = "cantidad",nullable = false)
    private Integer cantidad;
	
	@Column(name = "precio_unitario", nullable = false, precision = 10, scale = 2)
    private BigDecimal precioUnitario;
	
	@Column(name = "descuento", precision = 10, scale = 2)
    private BigDecimal descuento;
	
	@Column(name = "subtotal_linea", precision = 10, scale = 2, insertable = false, updatable = false)
	private BigDecimal subtotalLinea;
	
	@CreationTimestamp
    @Column(name = "fecha_creacion", 
            updatable = false,
            insertable = false,
            columnDefinition = "TIMESTAMP DEFAULT CURRENT_TIMESTAMP")
    private Timestamp fechaCreacion;

}
