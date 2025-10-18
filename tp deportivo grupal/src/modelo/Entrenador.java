package modelo;

import java.time.LocalDate;
import java.time.Period;

public class Entrenador extends Persona {

   
       private String estrategiaFav;
       
	
	   public Entrenador(int idPersona, String nombre, String apellido, String dni, LocalDate fechaNacimiento,
			String estrategiaFav) {
		super(idPersona, nombre, apellido, dni, fechaNacimiento);
		this.estrategiaFav = estrategiaFav;
	}

	   public String getEstrategiaFav() {
		   return estrategiaFav;
	   }

	   public void setEstrategiaFav(String estrategiaFav) {
		   this.estrategiaFav = estrategiaFav;
	   }

	   public boolean equalsPorEstrategia(Entrenador e) {
		   return this.getEstrategiaFav().equalsIgnoreCase(e.getEstrategiaFav());
	   }

	   @Override
	   public String toString() {
	       return String.format("Entrenador [ID=%d, Nombre=%s %s, DNI=%s, Edad=%d, Estrategia=%s]",
	           getIdPersona(), getNombre(), getApellido(), getDni(), getEdad(), estrategiaFav);
	   }

	   public int getEdad() {
		    return Period.between(fechaNacimiento, LocalDate.now()).getYears();
		}



       
	

	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

}
