package tipos;

import java.time.LocalDateTime;
import java.util.Objects;



public class Mascota {
	private final String id;
	private Raza raza;

	private LocalDateTime fechaInicio;
	private Color color;
	private Estado estado;
	private Double Precio;

	public Mascota(String id, Raza raza, LocalDateTime fechaInicio, Color color, Estado estado, Double Precio) {
		if (id == null || id.trim().isEmpty()) {
			throw new IllegalArgumentException("El nombre no puede estar vacío.");
		}
		if (raza == null) {
			throw new IllegalArgumentException("La raza no puede ser nula.");
		}
		if (fechaInicio == null || fechaInicio.isAfter(LocalDateTime.now())) {
			throw new IllegalArgumentException("La fecha no puede ser nula ni futura.");
		}
		if (color == null) {
			throw new IllegalArgumentException("El color no puede estar vacío.");
		}
		if (Precio == null) {
			throw new IllegalArgumentException("El precio no puede estar vacío.");
		}
		if (Precio < 0) {
		    throw new IllegalArgumentException("El precio no puede ser negativo.");
		}
		
		this.id = id;
		this.raza = raza;
		this.fechaInicio = fechaInicio;
		this.color = color;
		this.estado = estado;
		this.Precio = Precio;

	}
	
	

	
	public Raza getRaza() {
		return raza;
	}


	public void setRaza(Raza raza) {
		this.raza = raza;
	}


	public LocalDateTime getFechaInicio() {
		return fechaInicio;
	}


	public void setFechaInicio(LocalDateTime fechaInicio) {
		this.fechaInicio = fechaInicio;
	}


	public Color getColor() {
		return color;
	}


	public void setColor(Color color) {
		this.color = color;
	}


	public Double getPrecio() {
		return Precio;
	}


	public void setPrecio(Double precio) {
		Precio = precio;
	}


	public String getId() {
		return id;
	}


	public int calcularEdad() {
		return LocalDateTime.now().getYear() - fechaInicio.getYear();
	}

	public Estado getEstado() {
		return estado;
	}

	public void setEstado(Estado estado) {
		this.estado = estado;
	}


	@Override
	public int hashCode() {
		return Objects.hash(id);
	}





	public boolean equals(Object obj) {
		if (this == obj) //Mira si los objetos son iguales
			return true;
		if (obj == null) //Mira si el bjeto a meter es nulo
			return false;
		if (getClass() != obj.getClass()) //Mira si las clases son diferentes
			return false;
		Mascota other = (Mascota) obj;
		return Objects.equals(id, other.id);
	}
	
	@Override
	public String toString() {
		return "Mascota " + "["  + id + ", " + raza + ", " + calcularEdad() + " año " + ", " + color + ", " + estado + ", " + Precio + "€" + "]";
	}
	
}
