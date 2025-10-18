package modelo;

public class Posicion {
    private Equipo equipo;
    private int puntos;

    public Posicion(Equipo equipo, int puntos) {
        this.equipo = equipo;
        this.puntos = puntos;
    }

    public Equipo getEquipo() { return equipo; }
    public int getPuntos() { return puntos; }

    @Override
    public String toString() {
        return "Equipo: " + equipo.getNombre() + " | Puntos: " + puntos;
    }
}
