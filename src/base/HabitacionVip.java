package base;

public class HabitacionVip extends Habitacion{

	private double suplementoVip;

	public HabitacionVip() {
		
	}

	public HabitacionVip(int numHabitacion, int numOcupantes, int precioPersona, double suplementoVip) {
		super(numHabitacion, numOcupantes, precioPersona);
		this.suplementoVip = suplementoVip;
	}

	public double getSuplementoVip() {
		return suplementoVip;
	}

	public void setSuplementoVip(double suplementoVip) {
		this.suplementoVip = suplementoVip;
	}

	@Override
	public String toString() {
		return "HabitacionVip Suplemento: " + suplementoVip + ", NumHab: " + getNumHabitacion()
				+ " NumOcupantes" + getNumOcupantes() + " PrecioPersona " + getPrecioPersona();
	}
	
	@Override
	public double obtenerPrecioHabitacion() {
		return getPrecioPersona() * getNumOcupantes() + suplementoVip;
	}
	
	
	
}
