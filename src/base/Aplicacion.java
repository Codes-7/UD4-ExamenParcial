package base;

import java.io.*;
import java.util.*;



public class Aplicacion {
	
	private static ArrayList <Habitacion> habitaciones = new ArrayList <Habitacion>();
	private static ArrayList <HabitacionVip> habitacionesVip = new ArrayList <HabitacionVip>();

	public static void main(String[] args) {
		
		//---------------- CARGAR DATOS ------------------
		try {
			File file = new File ("./src/habitaciones.txt");
			Scanner scFile = new Scanner (file);
			scFile.nextLine();
			
			String linea;
			
			while (scFile.hasNextLine()) {
				Habitacion habitacion = new Habitacion ();
				linea = scFile.nextLine();
				String [] campos = linea.split(":");
				habitacion.setNumHabitacion(Integer.parseInt(campos[0]));
				habitacion.setNumOcupantes(Integer.parseInt(campos [1]));
				habitacion.setPrecioPersona(Integer.parseInt(campos [2]));
				habitaciones.add(habitacion);
			}
			
			scFile.close();
			//System.out.println(habitaciones.toString());
			System.out.println("Datos cargados correctamente.");
					
		} catch (Exception e) {
			System.out.println("Error al cargar el archivo." + e.getMessage());
		}
		
		//---------------- MOSTRAR DATOS ------------------
		System.out.println("Habitaciones: ");
		for (Habitacion h : habitaciones) {
			System.out.println(h.toString() + " | Precio habitacion: " + h.obtenerPrecioHabitacion());
		}
		System.out.println("================");
		
		//----------------- INTRODUCIR Y MOSTRAR DATOS HABITACIONES VIP --------------------
		
		habitacionesVip.add(new HabitacionVip (301, 2, 40, 20));
		habitacionesVip.add(new HabitacionVip (401, 1, 50, 20));
		habitacionesVip.add(new HabitacionVip (402, 4, 50, 20));
		
		System.out.println("Habitaciones VIP:");
		for (HabitacionVip hv : habitacionesVip) {
			System.out.println(hv.toString() + " | Precio de la habitación: " +hv.obtenerPrecioHabitacion());
		}
		System.out.println("================");
		
		//------------------------- HOTEL VIP -----------------------------------
		HotelVip hv1 = new HotelVip();
		HotelVip hv2 = new HotelVip();
		hv1.setNombre("Hotel1");
		hv2.setNombre("Hotel2");
		hv1.anadirHabitacion(habitacionesVip.get(0));
		hv1.anadirHabitacion(habitacionesVip.get(1));
		hv2.anadirHabitacion(habitacionesVip.get(2));
		
		System.out.println("Hoteles VIP:");
		System.out.println(hv1);
		System.out.println(hv2);
			
		//------------------------------- MODIFICAR DATOS----------------------
		Scanner sc = new Scanner (System.in);
		
		Habitacion existe = null;
		int j = 0;
		int posicion = -1;
		
		System.out.println("Introduzca el número de habitación cuyo nº de ocupantes desea modificar:");
		int buscar = sc.nextInt();
		sc.nextLine();
		
		for (Habitacion h : habitaciones) {
			if (h.getNumHabitacion() == buscar) {
				existe = h;
				posicion = j;
			}
			j++;		
		}
		if (existe == null) {
			System.out.println("El número de habitación introducido no existe.");
			return;
		}
		
		System.out.println("Introduzca el nuevo nº de ocupantes:");
		int nuevo = sc.nextInt();
		sc.nextLine();
		
		if (nuevo < 0 || nuevo > 4) {
			System.out.println("El número de ocupantes introducido no es correcto.");
			return;
		}
		habitaciones.get(posicion).setNumOcupantes(nuevo);
		
		System.out.println("Nuevo precio de la habitacion: " +habitaciones.get(posicion).obtenerPrecioHabitacion());
		
		//----------------------------------- GUARDAR DATOS -------------------------
		
		try {
			File file = new File ("nuevo-habitaciones.txt");
			PrintWriter pw = new PrintWriter (file);
			
			for (int i = 0; i < habitaciones.size(); i++) {
				pw.print(habitaciones.get(i).getNumHabitacion() + ":");
				pw.print(habitaciones.get(i).getNumOcupantes() + ":");
				pw.println(habitaciones.get(i).getPrecioPersona());
			}
			pw.close();
			System.out.println("Datos guardados correctamente.");
		} catch (Exception e) {
			System.out.println("Error al guardar los datos." + e.getMessage());
		}

		
	}

}
