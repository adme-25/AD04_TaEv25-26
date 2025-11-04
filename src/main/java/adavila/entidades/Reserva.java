package adavila.entidades;

import java.util.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "reserva")
public class Reserva {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id")
		private int id;
	@Column(name = "fecha")
		private Date fecha;
	@Column(name = "numPlazas")
		private int numPlazas;
	@OneToOne
	@JoinColumn (name = "pasajero_id")
	   	private Pasajero pasajero;
	@OneToOne
	@JoinColumn(name="viaje_id")
	    private Viaje viaje;

	public Reserva() {
		super();
	}
	public Reserva( Date fecha, int numPlazas, Pasajero pasajero, Viaje viaje) {
		super();
		this.fecha = fecha;
		this.numPlazas = numPlazas;
		this.pasajero = pasajero;
		this.viaje = viaje;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public Date getFecha() {
		return fecha;
	}
	public void setFecha(Date fecha) {
		this.fecha = fecha;
	}
	public int getNumPlazas() {
		return numPlazas;
	}
	public void setNumPlazas(int numPlazas) {
		this.numPlazas = numPlazas;
	}
	public Pasajero getPasajero() {
		return pasajero;
	}
	public void setPasajero(Pasajero pasajero) {
		this.pasajero = pasajero;
	}
	public Viaje getViaje() {
		return viaje;
	}
	public void setViaje(Viaje viaje) {
		this.viaje = viaje;
	}
	@Override
	public String toString() {
		return "Reserva [id=" + id + ", fecha=" + fecha + ", numPlazas=" + numPlazas + ", pasajero=" + pasajero
				+ ", viaje=" + viaje + "]";
	}
}
