package modelo;

import java.time.LocalDate;
import java.time.Period;

public class Jugador extends Persona {
	
	private int nroCamiseta;
	private String posicion;
	private double estatura ;
	private double peso ;


	public Jugador(int idPersona, String nombre, String apellido, String dni, LocalDate fechaNacimiento,
			int nroCamiseta, String posicion, double estatura, double peso) {
		super(idPersona, nombre, apellido, dni, fechaNacimiento);
		this.nroCamiseta = nroCamiseta;
		this.posicion = posicion;
		this.estatura = estatura;
		this.peso = peso;
	}

	public int getNroCamiseta() {
		return nroCamiseta;
	}

	public void setNroCamiseta(int nroCamiseta) {
		this.nroCamiseta = nroCamiseta;
	}

	public String getPosicion() {
		return posicion;
	}

	public void setPosicion(String posicion) {
		this.posicion = posicion;
	}

	public double getEstatura() {
		return estatura;
	}

	public void setEstatura(double estatura) {
		this.estatura = estatura;
	}

	public double getPeso() {
		return peso;
	}

	public void setPeso(double peso) {
		this.peso = peso;
	}

	
	public boolean equalsPorCamiseta(Jugador j) {
	    return j != null && this.getNroCamiseta() == j.getNroCamiseta();
	}

	@Override
	public String toString() {
	    return String.format("Jugador [ID=%d, %s %s, DNI=%s, Edad=%d, Camiseta=%d, Posición=%s, %.2fm, %.1fkg]",
	        getIdPersona(), getNombre(), getApellido(), getDni(), getEdad(), nroCamiseta, posicion, estatura, peso);
	}



	//**************************************** METODOS ********************************************************
	public boolean esMayorDeEdad() {
	    return getEdad() >= 18;
	}

	@Override
	public int getEdad() {
	    return Period.between(getFechaNacimiento(), LocalDate.now()).getYears();
	}




}
