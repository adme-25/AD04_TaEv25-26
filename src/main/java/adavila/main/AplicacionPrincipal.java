package adavila.main;

import java.util.Scanner;

import adavila.servicios.ConductorService;
import adavila.servicios.PasajeroService;
import adavila.servicios.ReservaService;
import adavila.servicios.ViajesService;

public class AplicacionPrincipal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner teclado = new Scanner(System.in);
		
		int seleccion;
		do {
			seleccion = menu(teclado);
			switch(seleccion) {
				case 1:{
					System.out.println("Has seleccionado Crear conductor");
					ConductorService.crearConductor(teclado);
					break;
				}
				case 2:{
					System.out.println("Has seleccionado Crear viaje");
					ViajesService.crearViaje(teclado);
					break;
				}
				case 3:{
					System.out.println("Has seleccionado Buscar viajes disponibles");
					ViajesService.viajesDisponibles();
					break;
				}
				case 4:{
					System.out.println("Has seleccionado Crear pasajero");
					PasajeroService.crearPasajero(teclado);
					break;
				}
				case 5:{
					System.out.println("Has seleccionado Crear reserva");
					ReservaService.crearReserva(teclado);
					break;
				}
				case 6:{
					System.out.println("Has seleccionado Cancelar reserva");
					ReservaService.cancelarReserva(teclado);
					break;
				}
				case 7:{
					System.out.println("Has seleccionado Listar viajes");
					ViajesService.listaViajes();
					break;
				}
				case 8:{
					System.out.println("Has salido de la aplicación");
					break;
				}
			}
		} while (seleccion != 8);
	}
	
	public static int menu(Scanner teclado) {
		System.out.println("=== Menú de Gestion de Viajes Compartidos ===");
		System.out.println("1. Crear conductor\n2. Crear viaje\n3. Buscar viajes disponibles\n4. Crear pasajero\n5. Crear reserva\n6. Cancelar reserva\n7. Listar viajes\n8. salir");
		System.out.print("Introduce el número de tu opción: ");
		int opcion = teclado.nextInt();
		teclado.nextLine();
		return opcion;
	}
}
