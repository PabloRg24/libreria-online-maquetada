package init.model;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@AllArgsConstructor
@NoArgsConstructor
@Data
@Entity
@Table(name="ventas")
public class Venta {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int idVenta;
	@ManyToOne()
	@JoinColumn(name="idCliente",referencedColumnName = "idCliente")
	private Cliente cliente;
	@ManyToOne()
	@JoinColumn(name="idLibro",referencedColumnName = "isbn")
	private Libro libro;
	private LocalDateTime fecha;
	
	public Venta(Cliente cliente, Libro libro, LocalDateTime fecha) {
		this.cliente = cliente;
		this.libro = libro;
		this.fecha = fecha;
	}
	
	
}


// @ManyToOne: un cliente puede hacer muchas ventas y un libro puede aparcer en muchas ventas. Es como el "ticket de compra" 
// que guarda quien compró , que compró y cuándo. 
// Las anotaciones @Entity, @Table, @Id son como decirle a Java: "esta clase no es solo datos en memoria, vive en una tabla MySql".