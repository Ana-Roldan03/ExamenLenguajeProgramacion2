package model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;

@Entity
@Table(name="Habitacion")
@NamedQuery(name="Habitacion.findAll", query="Select habitacion from Habitacion habitacion")
public class Habitacion {
	
	@Id
	@Column(name="idHabitacion")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int idHabitacion;
	
	@Column(name="numero")
	private int numero;
	
	@Column(name="tipo")
	private String tipo;
	
	@Column(name="disponibilidad")
	private String disponibilidad;
	
	@Column(name="precio")
	private double precio;
	

	public Habitacion() {

	}


	public int getIdHabitacion() {
		return idHabitacion;
	}


	public void setIdHabitacion(int idHabitacion) {
		this.idHabitacion = idHabitacion;
	}


	public int getNumero() {
		return numero;
	}


	public void setNumero(int numero) {
		this.numero = numero;
	}


	public String getTipo() {
		return tipo;
	}


	public void setTipo(String tipo) {
		this.tipo = tipo;
	}


	public String getDisponibilidad() {
		return disponibilidad;
	}


	public void setDisponibilidad(String disponibilidad) {
		this.disponibilidad = disponibilidad;
	}


	public double getPrecio() {
		return precio;
	}


	public void setPrecio(double precio) {
		this.precio = precio;
	}
	
}
