package modelo;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Partido {

	    private int idPartido ;
	    private String estadio;
	    private String temporada; 
	    private LocalDate fecha;
	    private Equipo equipoLocal;
	    private Equipo equipoVisitante;
	    private List<EstadisticaJugador> lstEstadisticas ; // el partido registra estadisticas 
		 // Número de la fecha del torneo
	    private Torneo torneo;
		private int numeroFecha;
	    private int golesLocal;
	    private int golesVisitante;
	    
	    
	   
	    public Partido(int idPartido, Torneo torneo, String temporada, LocalDate fecha, Equipo equipoLocal, Equipo equipoVisitante,
	    		String estadio	, int numeroFecha, int golesLocal, int golesVisitante) {
			super();
			this.idPartido=idPartido;
			this.estadio = estadio;
			this.temporada = temporada;
			this.fecha = fecha;
			this.equipoLocal = equipoLocal;
			this.equipoVisitante = equipoVisitante;
			this.torneo = torneo;
			this.numeroFecha = numeroFecha;
			this.golesLocal = golesLocal;
			this.golesVisitante = golesVisitante;
			this.lstEstadisticas = new ArrayList<EstadisticaJugador>(); // inicio la lista vacia 

		}


		public int getIdPartido() {
			return idPartido;
		}


		public void setIdPartido(int idPartido) {
			this.idPartido = idPartido;
		}


		public Torneo getTorneo() {
			return torneo;
		}


		public void setTorneo(Torneo torneo) {
			this.torneo = torneo;
		}


	    public int getGolesLocal() {
			return golesLocal;
		}


		public void setGolesLocal(int golesLocal) {
			this.golesLocal = golesLocal;
		}


		public int getGolesVisitante() {
			return golesVisitante;
		}


		public void setGolesVisitante(int golesVisitante) {
			this.golesVisitante = golesVisitante;
		}


		public void setLstEstadisticas(List<EstadisticaJugador> lstEstadisticas) {
			this.lstEstadisticas = lstEstadisticas;
		}
		
		public String getEstadio() {
			return estadio;
		}


		public void setEstadio(String estadio) {
			this.estadio = estadio;
		}


		public String getTemporada() {
			return temporada;
		}


		public void setTemporada(String temporada) {
			this.temporada = temporada;
		}


		public LocalDate getFecha() {
			return fecha;
		}


		public void setFecha(LocalDate fecha) {
			this.fecha = fecha;
		}


		public Equipo getEquipoLocal() {
			return equipoLocal;
		}


		public void setEquipoLocal(Equipo equipoLocal) {
			this.equipoLocal = equipoLocal;
		}


		public Equipo getEquipoVisitante() {
			return equipoVisitante;
		}


		public void setEquipoVisitante(Equipo equipoVisitante) {
			this.equipoVisitante = equipoVisitante;
		}


		@Override
		public String toString() {
		    return "Partido: " + equipoLocal.getNombre() + " vs " + equipoVisitante.getNombre() +
		           " | Torneo: " + torneo.getNombre() +
		           " | Fecha: " + fecha +
		           " | Número de Fecha: " + numeroFecha +
		           " | Estadio: " + estadio +
		           " | Goles: " + golesLocal + "-" + golesVisitante;
		}


		public void agregarEstadistica(EstadisticaJugador est) 
		{ lstEstadisticas.add(est); }
		
		public List<EstadisticaJugador> getLstEstadisticas() {
			return lstEstadisticas;
			}


		public int getNumeroFecha() {
			return numeroFecha;
		}


		public void setNumeroFecha(int numeroFecha) {
			this.numeroFecha = numeroFecha;
		}
	
	    
	
	
	
	
	
	
	
}
