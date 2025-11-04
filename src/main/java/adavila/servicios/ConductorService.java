package adavila.servicios;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;

import adavila.entidades.Conductor;

public class ConductorService{
	
	public static void crearConductor(Scanner teclado) {
	
	    System.out.print("Introduce el nombre del conductor: ");
	    String nombre = teclado.nextLine();
	    System.out.print("Introduce el modelo del vehículo: ");
	    String vehiculo = teclado.nextLine();
	    
		SessionFactory sf = ConexionService.crearSesion();
        Session session = sf.openSession();
	    
	    try {
	       Conductor nuevoConductor = new Conductor (nombre, vehiculo);
	         	
	       session.beginTransaction();
	       session.persist(nuevoConductor);
	       session.getTransaction().commit();
	       
	       System.out.println("El conductor con nombre: " + nuevoConductor.getNombre() + " se ha creado con Id: " + nuevoConductor.getId());
	    }
	    catch(Exception e) {
	       session.getTransaction().rollback();
	       e.printStackTrace();
	    }
	    finally {
	       session.close();
	       sf.close();
	    }
	}
}
