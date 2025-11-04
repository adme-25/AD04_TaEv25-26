package adavila.servicios;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;

import adavila.entidades.Pasajero;
import adavila.entidades.Reserva;
import adavila.entidades.Viaje;

public class ReservaService {

	public static void crearReserva(Scanner teclado) {

		System.out.println("Introduce el nombre del pasajero: ");
		String nomPasajero = teclado.nextLine();
		System.out.println("Introduce el id del viaje: ");
		int idViaje = teclado.nextInt();
		System.out.println("Introduce el número de plazas: ");
		int numPlazas = teclado.nextInt();
		
		SessionFactory sf = ConexionService.crearSesion();
        Session session = sf.openSession();
        
        try {
        	Viaje viaje = session.get(Viaje.class, idViaje);
        	
        	String consulta = "SELECT * FROM pasajero where nombre = '" + nomPasajero + "'";
        	Pasajero pasajero = (Pasajero) session.createNativeQuery(consulta).addEntity(Pasajero.class).getSingleResult();
        	
        	Reserva nuevaReserva = new Reserva (viaje.getFechaHora(),numPlazas, pasajero, viaje);
        	
        	session.beginTransaction();

        	session.persist(nuevaReserva);
        	        	
        	session.getTransaction().commit();
        	System.out.println("El id de tu reserva es:" + nuevaReserva.getId());

        }
        catch(Exception e) {
        	System.out.println("Realizado Rollback");
        	session.getTransaction().rollback();
        	e.printStackTrace();
        }
        finally {
        	session.close();
        	sf.close();
        }
	}
	public static void cancelarReserva(Scanner teclado) {
		System.out.println("Introduzca el Id de la reserva que quiere cancelar: ");
		int idReserva = teclado.nextInt();
		
		SessionFactory sf = ConexionService.crearSesion();
        Session session = sf.openSession();
        
        try {
        	Reserva nuevaReserva = session.get(Reserva.class, idReserva);
        	session.beginTransaction();
        	session.delete(nuevaReserva);
        	session.getTransaction().commit();
        	System.out.println("Tu reserva con Id " + nuevaReserva.getId() + " se ha cancelado");

        }
        catch(Exception e) {
        	System.out.println("Realizado Rollback");
        	session.getTransaction().rollback();
        	e.printStackTrace();
        }
        finally {
        	session.close();
        	sf.close();
        }
	}
}
