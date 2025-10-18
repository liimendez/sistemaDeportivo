package modelo;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Torneo {

     // atributos 

	private int idTorneo;
    private String nombre;
    private String temporada; 
    private List<Equipo> lstEquipo;
    private LocalDate fechaInicio;
    private LocalDate fechaFinal;
    
    
	public Torneo(int idTorneo,String nombre, String temporada, LocalDate fechaInicio,
			LocalDate fechaFinal) {
		super();
		this.idTorneo =idTorneo;
		this.nombre = nombre;
		this.temporada = temporada;
		this.lstEquipo = new ArrayList<Equipo>();
		this.fechaInicio = fechaInicio;
		this.fechaFinal = fechaFinal;
	}

	public int getIdTorneo() {
		return idTorneo;
	}

	public void setIdTorneo(int idTorneo) {
		this.idTorneo = idTorneo;
	}

	public String getNombre() {
		return nombre;
	}


	public void setNombre(String nombre) {
		this.nombre = nombre;
	}


	public String getTemporada() {
		return temporada;
	}


	public void setTemporada(String temporada) {
		this.temporada = temporada;
	}


	public List<Equipo> getLstEquipo() {
		return lstEquipo;
	}


	public void setLstEquipo(List<Equipo> lstEquipo) {
		this.lstEquipo = lstEquipo;
	}


	public LocalDate getFechaInicio() {
		return fechaInicio;
	}


	public void setFechaInicio(LocalDate fechaInicio) {
		this.fechaInicio = fechaInicio;
	}


	public LocalDate getFechaFinal() {
		return fechaFinal;
	}


	public void setFechaFinal(LocalDate fechaFinal) {
		this.fechaFinal = fechaFinal;
	}


	
	
	
	
	// agregar equipos 
 
	

	public String toString() {
	    StringBuilder equiposStr = new StringBuilder();
	    for (Equipo e : lstEquipo) {
	        equiposStr.append(e.getNombre()).append(", ");
	    }
	    if (equiposStr.length() > 0) equiposStr.setLength(equiposStr.length() - 2);
	    return String.format("Torneo [ID=%d, Nombre=%s, Temporada=%s, Equipos=[%s], FechaInicio=%s, FechaFinal=%s]",
	            idTorneo, nombre, temporada, equiposStr, fechaInicio, fechaFinal);
	}

	public void agregarEquipo(Equipo equipo) {
		lstEquipo.add(equipo);
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((fechaFinal == null) ? 0 : fechaFinal.hashCode());
		result = prime * result + ((fechaInicio == null) ? 0 : fechaInicio.hashCode());
		result = prime * result + ((lstEquipo == null) ? 0 : lstEquipo.hashCode());
		result = prime * result + ((nombre == null) ? 0 : nombre.hashCode());
		result = prime * result + ((temporada == null) ? 0 : temporada.hashCode());
		return result;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (!(obj instanceof Torneo))
			return false;
		Torneo other = (Torneo) obj;
		if (fechaFinal == null) {
			if (other.fechaFinal != null)
				return false;
		} else if (!fechaFinal.equals(other.fechaFinal))
			return false;
		if (fechaInicio == null) {
			if (other.fechaInicio != null)
				return false;
		} else if (!fechaInicio.equals(other.fechaInicio))
			return false;
		if (lstEquipo == null) {
			if (other.lstEquipo != null)
				return false;
		} else if (!lstEquipo.equals(other.lstEquipo))
			return false;
		if (nombre == null) {
			if (other.nombre != null)
				return false;
		} else if (!nombre.equals(other.nombre))
			return false;
		if (temporada == null) {
			if (other.temporada != null)
				return false;
		} else if (!temporada.equals(other.temporada))
			return false;
		return true;
	}


	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
