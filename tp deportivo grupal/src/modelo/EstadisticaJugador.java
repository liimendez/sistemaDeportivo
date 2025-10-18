package modelo;

public class EstadisticaJugador {

	
	   private int idEstadisticas;
	    private int goles;
	    private int asistencias;
	    private int minutosJugados;
	    private Jugador jugador;
	    private Partido partido;
	    
	
		public EstadisticaJugador(int idEstadisticas, int goles, int asistencias, int minutosJugados, Jugador jugador,
				Partido partido) {
			super();
			this.idEstadisticas = idEstadisticas;
			this.goles = goles;
			this.asistencias = asistencias;
			this.minutosJugados = minutosJugados;
			this.jugador = jugador;
			this.partido = partido;
		}
		public int getIdEstadisticas() {
			return idEstadisticas;
		}
		public void setIdEstadisticas(int idEstadisticas) {
			this.idEstadisticas = idEstadisticas;
		}
		public int getGoles() {
			return goles;
		}
		public void setGoles(int goles) {
			this.goles = goles;
		}
		public int getAsistencias() {
			return asistencias;
		}
		public void setAsistencias(int asistencias) {
			this.asistencias = asistencias;
		}
		public int getMinutosJugados() {
			return minutosJugados;
		}
		public void setMinutosJugados(int minutosJugados) {
			this.minutosJugados = minutosJugados;
		}
		public Jugador getJugador() {
			return jugador;
		}
		public void setJugador(Jugador jugador) {
			this.jugador = jugador;
		}
		public Partido getPartido() {
			return partido;
		}
		public void setPartido(Partido partido) {
			this.partido = partido;
		}
		@Override
		public int hashCode() {
			final int prime = 31;
			int result = 1;
			result = prime * result + asistencias;
			result = prime * result + goles;
			result = prime * result + idEstadisticas;
			result = prime * result + ((jugador == null) ? 0 : jugador.hashCode());
			result = prime * result + minutosJugados;
			result = prime * result + ((partido == null) ? 0 : partido.hashCode());
			return result;
		}
		@Override
		public boolean equals(Object obj) {
			if (this == obj)
				return true;
			if (!(obj instanceof EstadisticaJugador))
				return false;
			EstadisticaJugador other = (EstadisticaJugador) obj;
			if (asistencias != other.asistencias)
				return false;
			if (goles != other.goles)
				return false;
			if (idEstadisticas != other.idEstadisticas)
				return false;
			if (jugador == null) {
				if (other.jugador != null)
					return false;
			} else if (!jugador.equals(other.jugador))
				return false;
			if (minutosJugados != other.minutosJugados)
				return false;
			if (partido == null) {
				if (other.partido != null)
					return false;
			} else if (!partido.equals(other.partido))
				return false;
			return true;
		}
		@Override
		public String toString() {
		    return "Jugador: " + jugador.getNombre() + " " + jugador.getApellido() +
		           " | DNI: " + jugador.getDni() +
		           " | N° Camiseta: " + jugador.getNroCamiseta() +
		           " | Posición: " + jugador.getPosicion() +
		           " | Goles: " + goles +
		           " | Asistencias: " + asistencias +
		           " | Minutos Jugados: " + minutosJugados;
		}

	    
	     
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
