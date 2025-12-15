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

@Entity(name = "ProductoEntity")
@Table(name = "Productos")
public class ProductoEntity implements Serializable{
private static final long serialVersionUID = 1L;
	
	@Id
	@Column(name = "id_producto")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(name = "codigo_producto", length = 20, nullable = false)
    private String codigoProducto;
	
	@Column(name = "nombre", length = 200, nullable = false)
    private String nombres;
	
	@Column(name = "descripcion")
    private String descripcion;
	
	@Column(name = "categoria", length = 100)
    private String categoria;
	
	@Column(name = "precio_unitario", precision = 10, scale = 2, nullable = false)
    private BigDecimal precio;
	
	@Column(name = "stock_disponible")
	private Integer stock;
	
	@Column(name = "estado", length = 1)
    private String estado;
	
	@CreationTimestamp
    @Column(name = "fecha_creacion", 
            updatable = false,
            insertable = false,
            columnDefinition = "TIMESTAMP DEFAULT CURRENT_TIMESTAMP")
    private Timestamp fechaCreacion;
}
