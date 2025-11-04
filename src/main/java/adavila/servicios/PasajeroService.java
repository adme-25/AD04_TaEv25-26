package adavila.servicios;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;

import adavila.entidades.Pasajero;

public class PasajeroService {
	
	public static void crearPasajero(Scanner teclado) {
		
		System.out.print("Introduce el nombre: ");
		String nombre = teclado.nextLine();
		System.out.print("Introduce el email: ");
		String email = teclado.nextLine();
		
		SessionFactory sf = ConexionService.crearSesion();
	    Session session = sf.openSession();
	    
        try {
        	Pasajero nuevoPasajero = new Pasajero(nombre, email);
        	
        	session.beginTransaction();
        	session.persist(nuevoPasajero);
        	session.getTransaction().commit();
        	
        	System.out.println("El pasajero " + nuevoPasajero.getNombre() + " se ha creado con Id: " + nuevoPasajero.getId());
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
