package modelo;

public class Ganador {
    private int numeroFecha;       // número de la fecha del torneo
    private Equipo equipoGanador;  // referencia al equipo ganador
    private int cantidadGoles;     // goles que marcó en el partido

    public Ganador(int numeroFecha, Equipo equipoGanador, int cantidadGoles) {
        this.numeroFecha = numeroFecha;
        this.equipoGanador = equipoGanador;
        this.cantidadGoles = cantidadGoles;
    }

    public int getNumeroFecha() { return numeroFecha; }
    public Equipo getEquipoGanador() { return equipoGanador; }
    public int getCantidadGoles() { return cantidadGoles; }

    @Override
    public String toString() {
        return "Fecha: " + numeroFecha +
               " | Equipo ganador: " + equipoGanador.getNombre() +
               " | Goles: " + cantidadGoles;
    }
}
