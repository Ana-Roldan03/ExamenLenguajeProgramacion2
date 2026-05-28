package model;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;

@Entity
@Table(name="Reservas")
@NamedQuery(name="Reservas.findAll", query="Select reserva from Reservas reserva")
public class Reservas {
	
	@Id
	@Column(name="idReserva")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int idReserva;
	
	@Column(name="idCliente")
	private int idCliente;
	
	@Column(name="idHabitacion")
	private int idHabitacion;
	
	@Column(name="fechaInicio")
	private LocalDate fechaInicio;
	
	@Column(name="fechaFin")
	private LocalDate fechaFin;
	
	@Column(name="contactoReserva")
	private String contactoReserva;
	
	@Column(name="cantidadPersonas")
	private int cantidadPersonas;

	public Reservas() {
		
	}

	public int getIdReserva() {
		return idReserva;
	}

	public void setIdReserva(int idReserva) {
		this.idReserva = idReserva;
	}

	public int getIdCliente() {
		return idCliente;
	}

	public void setIdCliente(int idCliente) {
		this.idCliente = idCliente;
	}

	public int getIdHabitacion() {
		return idHabitacion;
	}

	public void setIdHabitacion(int idHabitacion) {
		this.idHabitacion = idHabitacion;
	}

	public LocalDate getFechaInicio() {
		return fechaInicio;
	}

	public void setFechaInicio(LocalDate fechaInicio) {
		this.fechaInicio = fechaInicio;
	}

	public LocalDate getFechaFin() {
		return fechaFin;
	}

	public void setFechaFin(LocalDate fechaFin) {
		this.fechaFin = fechaFin;
	}

	public String getContactoReserva() {
		return contactoReserva;
	}

	public void setContactoReserva(String contactoReserva) {
		this.contactoReserva = contactoReserva;
	}

	public int getCantidadPersonas() {
		return cantidadPersonas;
	}

	public void setCantidadPersonas(int cantidadPersonas) {
		this.cantidadPersonas = cantidadPersonas;
	}
	
}
