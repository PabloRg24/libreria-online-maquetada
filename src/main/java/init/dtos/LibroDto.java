package init.dtos;

import init.model.Libro;
import init.model.Tema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class LibroDto {
	private int isbn;
	private String titulo;
	private String autor;
	private int paginas;
	private double precio;
	private TemaDto temaDto;
}


//DTO significa Data Transfer Object. Son clases "ligeras" que se usan para transportar
//datos entre capas, sin cargar con todo el peso del modelo.
//Image que tienes una ficha de empleado con 50 campos(direccion,historial medico, salario..). Si solo necesitas mostrar el nombre y el 
//email en pantalla, creas un "sobre" pequeño solo con esos datos.