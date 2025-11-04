package adavila.servicios;

import org.hibernate.SessionFactory;
import org.hibernate.boot.Metadata;
import org.hibernate.boot.MetadataSources;
import org.hibernate.boot.registry.StandardServiceRegistry;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;

import adavila.entidades.Conductor;
import adavila.entidades.Pasajero;
import adavila.entidades.Reserva;
import adavila.entidades.Viaje;

public class ConexionService {

	public static SessionFactory crearSesion() {
		
		StandardServiceRegistry standardRegistry = new StandardServiceRegistryBuilder()
			    .configure("Hibernate.cfg.xml")
			    .build();

		Metadata metadata = new MetadataSources(standardRegistry)
			    .addAnnotatedClass(Conductor.class)
			    .addAnnotatedClass(Viaje.class)
			    .addAnnotatedClass(Reserva.class)
			    .addAnnotatedClass(Pasajero.class)
			    .getMetadataBuilder()
			    .build();

		SessionFactory sessionFactory = metadata.getSessionFactoryBuilder()
			    .build();
		return sessionFactory;
	}
}
