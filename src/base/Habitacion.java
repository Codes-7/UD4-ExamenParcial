package base;

public class Habitacion {

	private int numHabitacion;
	private int numOcupantes;
	private int precioPersona;
	
	//CONSTRUCTORES
	public Habitacion() {
		
	}

	public Habitacion(int numHabitacion, int numOcupantes, int precioPersona) {
		super();
		this.numHabitacion = numHabitacion;
		this.numOcupantes = numOcupantes;
		this.precioPersona = precioPersona;
	}
	
	//GETTERS Y SETTERS
	public int getNumHabitacion() {
		return numHabitacion;
	}

	public void setNumHabitacion(int numHabitacion) {
		this.numHabitacion = numHabitacion;
	}

	public int getNumOcupantes() {
		return numOcupantes;
	}

	public void setNumOcupantes(int numOcupantes) {
		this.numOcupantes = numOcupantes;
	}

	public int getPrecioPersona() {
		return precioPersona;
	}

	public void setPrecioPersona(int precioPersona) {
		this.precioPersona = precioPersona;
	}

	//MÉTODOS
	public double obtenerPrecioHabitacion() {
		return precioPersona * numOcupantes;
	}

	//TOSTRING
	public String toString() {
		return "Número de habitación: " + numHabitacion + " | Número de ocupantes: " + numOcupantes + " | Precio por personas: "
				+ precioPersona;
	}
}
