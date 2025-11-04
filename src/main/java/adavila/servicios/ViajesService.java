package adavila.servicios;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;

import adavila.entidades.Conductor;
import adavila.entidades.Viaje;

public class ViajesService {
	
	public static void crearViaje(Scanner leerTeclado) {
		
		System.out.print("Introduce el destino: ");
		String destino = leerTeclado.nextLine();
		System.out.print("Introduce el origen: ");
		String origen = leerTeclado.nextLine();
		
		Date fecha = pedirFecha(leerTeclado);
		
		System.out.print("Introduce el número de plazas: ");
		int plazas = leerTeclado.nextInt();
		System.out.print("Introduce el ID del conductor: ");
		int conductorId = leerTeclado.nextInt();
		leerTeclado.nextLine();
		
		SessionFactory sf = ConexionService.crearSesion();
        
        Session session = sf.openSession();
        
        try {
        	Conductor conductor = session.get(Conductor.class, conductorId);
        	Viaje nuevoViaje = new Viaje (destino, origen, fecha, plazas, conductor);
        	
        	session.beginTransaction();

        	session.persist(nuevoViaje);
        	
        	session.getTransaction().commit();
        	System.out.println("El id de tu viaje es:" + nuevoViaje.getId());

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
	
	public static void listaViajes() {
		SessionFactory  sf= ConexionService.crearSesion();
		Session session = sf.openSession();
		
        try {
        	session.beginTransaction();
        	
        	List<Viaje> viajes = session.createQuery("from Viaje").getResultList();
    		for(Viaje tempViaje : viajes) {
    			System.out.println(tempViaje);
    		}
        	session.getTransaction().commit();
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
	
	public static void viajesDisponibles() {
		SessionFactory  sf= ConexionService.crearSesion();
		Session session = sf.openSession();
		
        try {
        	session.beginTransaction();
        	
        	String consulta = "select *, plazas_disponibles(v.id) as plazasDisponibles from viaje v where plazas_disponibles(v.id) > 0;";
        	List<Object[]> resultado = session.createNativeQuery(consulta).getResultList();
    		
        	System.out.println("Id________DESTINO_________ORIGEN__________FECHA______HORA__________PLAZAS_____DISPONIBLES\n");        	
			
        	for(Object[] temp : resultado) {
    			int id = (int) temp[0];
    			String destino = (String) temp[1];
    			String origen = (String) temp[2];
    			Date fecha = (Date) temp[3];
    			int plazas = (int)temp[4];
    			//int idConductor = (int)temp[5];
    			int plazasDisponibles = (int)temp[6];
    			System.out.println(String.format("%-9s %-15s %-15s %-25s %-10d %-4d",
    		         	id, destino, origen, fecha, plazas, plazasDisponibles));
    		}
			System.out.println();
        	session.getTransaction().commit();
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
	
	public static Date pedirFecha(Scanner leerTeclado) {

		SimpleDateFormat formato = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
		Date fechaDate = null;
		
		while(fechaDate == null) {
			System.out.print("Introduce fecha y hora(YYYY-MM-DD hh:mm:ss): ");
			String fecha = leerTeclado.nextLine();
			
			try {
				fechaDate = formato.parse(fecha);
			} catch(ParseException e) {
				e.printStackTrace();
				System.out.println("Formato de fecha incorrecto. Introducela de nuevo(YYYY-MM-DD hh:mm:ss): ");
			}
		}
		return fechaDate;
	}
}
