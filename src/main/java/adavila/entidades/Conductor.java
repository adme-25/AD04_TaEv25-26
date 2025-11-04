package adavila.entidades;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.*;


@Entity
@Table(name = "conductor")
public class Conductor {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id")
		private int id;
	
	@Column(name = "nombre")
		private String nombre;
	
	@Column(name = "vehiculo")
		private String vehiculo;
	
	@OneToMany (cascade = { CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REFRESH })
	@JoinColumn(name="conductor_id")
	   	List <Viaje> viajes = new ArrayList<>();

	
	public Conductor() {
		super();
	}

	public Conductor(String nombre, String vehiculo) {
		super();
		this.nombre = nombre;
		this.vehiculo = vehiculo;
	}

	public List<Viaje> getViajes() {
		return viajes;
	}

	public void setViajes(List<Viaje> viajes) {
		this.viajes = viajes;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getVehiculo() {
		return vehiculo;
	}

	public void setVehiculo(String vehiculo) {
		this.vehiculo = vehiculo;
	}

	@Override
	public String toString() {
		return "Conductor [id=" + id + ", nombre=" + nombre + ", vehiculo=" + vehiculo + ", viajes=" + viajes + "]";
	}


}
