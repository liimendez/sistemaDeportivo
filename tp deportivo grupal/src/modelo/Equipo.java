package modelo;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Equipo {

	 private int idEquipo;
     private String nombre;
     private String codigo; /// tres letras del nombre se genera ramdon 
     private List<Jugador> lstJugadores; // el equipo tiene una lista de jugadores 
     private Entrenador entrenador;
     private LocalDate fechaFundacion;  // requerido para la busqueda de equipos en listas por fechas de fundacion... 
     
   

     public Equipo(int idEquipo, String nombre, Entrenador entrenador, LocalDate fechaFundacion) {
    	    this.idEquipo = idEquipo;
    	    this.nombre = nombre;
    	    this.codigo = generarCodigo(nombre);  // se genera el cod aleatorio... de 3 caracteres 
    	    this.entrenador = entrenador;
    	    this.lstJugadores = new ArrayList<>();
    	    this.fechaFundacion = fechaFundacion;
    	}


	 public LocalDate getFechaFundacion() {
			return fechaFundacion;
		}


		 public void setFechaFundacion(LocalDate fechaFundacion) {
			 this.fechaFundacion = fechaFundacion;
		 }

	 public int getIdEquipo() {
		 return idEquipo;
	 }

	 public void setIdEquipo(int idEquipo) {
		 this.idEquipo = idEquipo;
	 }

	 public String getNombre() {
		 return nombre;
	 }

	 public void setNombre(String nombre) {
		 this.nombre = nombre;
	 }

	 public String getCodigo() {
		 return codigo;
	 }

	 public void setCodigo(String codigo) {
		 this.codigo = codigo;
	 }

	 public List<Jugador> getLstJugadores() {
		 return lstJugadores;
	 }

	 public void setLstJugadores(List<Jugador> lstJugadores) {
		 this.lstJugadores = lstJugadores;
	 }

	 public Entrenador getEntrenador() {
		 return entrenador;
	 }

	 public void setEntrenador(Entrenador entrenador) {
		 this.entrenador = entrenador;
	 }

	 //Calculo de altura promedio de equipo: Escribir un metodo que calcule y retorne la
	 //altura promedio de un equipo.  cu 8
	    public double calcularAlturaPromedio() {
	        if (lstJugadores.isEmpty()) return 0.0;
	        double suma = 0;
	        for (Jugador j : lstJugadores) {
	            suma += j.getEstatura();
	        }
	        return suma / lstJugadores.size();
	    }

	    @Override
	    public String toString() {
	        StringBuilder jugadoresStr = new StringBuilder();
	        for (Jugador j : lstJugadores) {
	            jugadoresStr.append(j.getNombre()).append(" ").append(j.getApellido()).append(", ");
	        }
	        if (jugadoresStr.length() > 0) jugadoresStr.setLength(jugadoresStr.length() - 2); // quitar última coma
	        return String.format("Equipo [ID=%d, Nombre=%s, Codigo=%s, Entrenador=%s, Jugadores=[%s], FechaFundacion=%s]",
	                idEquipo, nombre, codigo, entrenador.getNombre() + " " + entrenador.getApellido(),
	                jugadoresStr, fechaFundacion);
	    }

	    
	    // ya fue verificado en el sistema de si es mayor o si tiene el mismo dni
	    
	    public void agregarJugador(Jugador j) throws Exception {
	   
	        lstJugadores.add(j);
	    }

	 
	 // eliminar jugadores  tambien se podria eliminar jugadores por nro de camiseta... pero es opcional 
	 public void eliminarJugador(Jugador ju) {
       lstJugadores.remove(ju);   
	 }
	
	 private String generarCodigo(String nombre) {
		    String mayus = nombre.toUpperCase().replaceAll("[^A-Z]", "");
		    if (mayus.length() < 3) {
		        return String.format("%-3s", mayus).replace(' ', 'X'); // rellena con X si no alcanza
		    }
		    // tomar 3 letras random del nombre
		    StringBuilder codigo = new StringBuilder();
		    for (int i = 0; i < 3; i++) {
		        int idx = (int) (Math.random() * mayus.length());
		        codigo.append(mayus.charAt(idx));
		    }
		    return codigo.toString();
		}
	
	
	 
	 
	 
	 
	 
	 
	 
	 
	
}
