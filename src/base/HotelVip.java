package base;

import java.util.ArrayList;

public class HotelVip {

	private String nombre;
	private ArrayList <HabitacionVip> habitacionesVip = new ArrayList <HabitacionVip>();
	
	//CONSTRUCTOR VACÍO
	public HotelVip() {
	
	}

	//GET Y SET DEL ATRIBUTO NOMBRE
	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	
	//MÉTODO
	public void anadirHabitacion(HabitacionVip nuevaHabitacion) {
		this.habitacionesVip.add(nuevaHabitacion);
	}

	//TOSTRING
	public String toString() {
		return "HotelVip nombre=" + nombre + " HabitacionesVip=" + habitacionesVip.toString();
	}
	
	
	
	
}
