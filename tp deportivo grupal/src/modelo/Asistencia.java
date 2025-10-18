package modelo;



public class Asistencia {
	private Jugador jugador;
	private int asistencias;

	public Asistencia(Jugador jugador, int asistencias) {
		this.jugador = jugador;
		this.asistencias = asistencias;
	}

	public Jugador getJugador() {
		return jugador;
	}

	public int getAsistencias() {
		return asistencias;
	}

	@Override
	public String toString() {
		return String.format("%s %s: %d asistencias",
				jugador.getNombre(), jugador.getApellido(), asistencias);
	}


	
	
	
	
	
	
	
	
	
	
}
