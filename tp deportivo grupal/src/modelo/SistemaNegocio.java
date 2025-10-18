package modelo;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class SistemaNegocio {

	
	private List<Torneo> listTorneos; // porque un torneo está compuesto por equipos y partidos, y queremos tener todos los torneos registrados.
	private List<Equipo> listEquipos; // porque un equipo puede participar en distintos torneos y queremos poder buscarlos por código o nombre.
	private List<Jugador> listJugadores; //opcional, pero muy recomendable si quieres consultar estadísticas, buscar por DNI o nombre, etc., aunque realmente los jugadores vivan en los equipos.
	private List<Entrenador> listEntrenadores; // por el mismo motivo que los jugadores... sin tener que andar recorriendo equipos... 
	private List<Partido> listPartidos;

	// listas para generar reportes
	private List<Ganador> listGanadores = new ArrayList<Ganador>();
	


	// constructor... 
	// las listas no se pasan por parametro 
	public SistemaNegocio() {
		super();	
		this.listTorneos =new ArrayList<Torneo>();
		this.listEquipos = new ArrayList<Equipo>();
		this.listJugadores = new ArrayList<Jugador>();
		this.listEntrenadores = new ArrayList<Entrenador>();
		this.listPartidos = new ArrayList<Partido>(); 
		this.listGanadores = new ArrayList<Ganador>();  
	}

@Override
	public String toString() {
		return "SistemaNegocio [listTorneos=" + listTorneos + ", listEquipos=" + listEquipos + ", listJugadores="
				+ listJugadores + ", listEntrenadores=" + listEntrenadores + ", listPartidos=" + listPartidos
				+ ", listGanadores=" + listGanadores + "]";
	}

	// getters y setters 
	public List<Torneo> getListTorneos() {
		return listTorneos;
	}


	public void setListTorneos(List<Torneo> listTorneos) {
		this.listTorneos = listTorneos;
	}


	public List<Equipo> getListEquipos() {
		return listEquipos;
	}


	public void setListEquipos(List<Equipo> listEquipos) {
		this.listEquipos = listEquipos;
	}


	public List<Jugador> getListJugadores() {
		return listJugadores;
	}


	public void setListJugadores(List<Jugador> listJugadores) {
		this.listJugadores = listJugadores;
	}


	public List<Entrenador> getListEntrenadores() {
		return listEntrenadores;
	}


	public void setListEntrenadores(List<Entrenador> listEntrenadores) {
		this.listEntrenadores = listEntrenadores;
	}


	
	// metodos a desarrollar... 
	
    // --- JUGADORES ---
    
	// lanza la excepcion al momento de agregar un jugador... si este es menor de edad entonces no se agrega al sistema... 
	
	public void agregarJugador(String nombre, String apellido, String dni, LocalDate fechaNacimiento,
	        int nroCamiseta, String posicion, double estatura, double peso) throws Exception {

	    // Verificar si ya existe un jugador con este DNI
	    Jugador existente = traerJugadorPorDni(dni);
	    
	    if (existente != null) {
	        throw new Exception("Ya existe un jugador con el DNI " + dni);
	    }

	    // 2 Crear jugador temporal y validamos edad 
	    Jugador temp = new Jugador(0, nombre, apellido, dni, fechaNacimiento, nroCamiseta, posicion, estatura, peso);
	    
	    if (!temp.esMayorDeEdad()) {
	        throw new Exception("El jugador debe ser mayor de edad");
	    }

	    //  Generar id
	    int id = 1;
	    if (!listJugadores.isEmpty()) {
	        id = listJugadores.get(listJugadores.size() - 1).getIdPersona() + 1;
	    }

	    //  Agregar jugador a la lista
	    listJugadores.add(new Jugador(id, nombre, apellido, dni, fechaNacimiento, nroCamiseta, posicion, estatura, peso));
	}

// metodo para traer un jugador por su nro de camiseta 
	public Jugador traerJugadorPorNro(int nro) {
	    int i = 0;
	    boolean encontrado = false;
	    Jugador j = null;

	    while (i < listJugadores.size() && !encontrado) {
	        if (listJugadores.get(i).getNroCamiseta()==nro) {
	            encontrado = true;
	            j = listJugadores.get(i);
	        } else {
	            i++;
	        }
	    }
	    return j;
	}
	public Jugador traerJugadorPorDni(String dni) {
	    int i = 0;
	    boolean encontrado = false;
	    Jugador j = null;

	    while (i < listJugadores.size() && !encontrado) {
	        if (listJugadores.get(i).getDni().equals(dni)) {
	            encontrado = true;
	            j = listJugadores.get(i);
	        } else {
	            i++;
	        }
	    }
	    return j;
	}
	
	///* GESTION DE ENTRENADORES *****************

    public Entrenador traerEntrenadorPorDni(String dni) {
        int i = 0;
        boolean encontrado = false;
        Entrenador e = null;

        while (i < listEntrenadores.size() && !encontrado) {
            if (listEntrenadores.get(i).getDni().equals(dni)) {
                encontrado = true;
                e = listEntrenadores.get(i);
            } else {
                i++;
            }
        }
        return e;
    }
    
    public boolean agregarEntrenador(String nombre, String apellido, String dni, LocalDate fechaNacimiento,
			String estrategiaFav) throws Exception {
    	
    	Entrenador buscado = traerEntrenadorPorDni(dni);
    	
    	if(buscado != null) {
    		throw new Exception ("ya existe entrenador ");		
    	
    	}
    	
    	int id = 1;
    	
   	    if (!listEntrenadores.isEmpty()) {
   	        id = listEntrenadores.get(listEntrenadores.size() - 1).getIdPersona() + 1;
   	    }
    	
    	return listEntrenadores.add(new Entrenador(id,nombre,apellido,dni,fechaNacimiento,estrategiaFav));
    }
	

 // ---   GESTION EQUIPOS 
    
    public Equipo traerEquipo(String nombre) { 	
    	int i = 0;
    	boolean encontrado = false;
    	Equipo e = null;

    	while(i<listEquipos.size() && !encontrado) {
    		if(listEquipos.get(i).getNombre().equalsIgnoreCase(nombre)) {
    			encontrado = true;
    			e = listEquipos.get(i);	
    		}else {
    			i++;
    		}

    	}
    	return e;
    }
    
    
    public boolean agregarEquipo(String nombre, Entrenador entrenador, LocalDate fechaFundacion) throws Exception  {
    	
    	if (entrenador == null) throw new Exception("El entrenador no puede ser nulo");
    	
    	if(traerEquipo(nombre)!=null) {
    		throw new Exception ("no puede repetirse el mismo nombre de equipo");
    	}
       	
	int id = 1;
    	
   	    if (!listEquipos.isEmpty()) {
   	        id = listEquipos.get(listEquipos.size() - 1).getIdEquipo() + 1;
   	    }   // incrementa el id teniendo en cuenta las altas y bajas... 
    	
 
        return listEquipos.add(new Equipo(id,nombre, entrenador, fechaFundacion));
    }
 
    public void quitarJugadorDeEquipo(Jugador j, Equipo eq) {
        eq.getLstJugadores().remove(j);
    }

    // --- TORNEOS ---
    public void agregarTorneo(String nombre, String temporada, LocalDate fechaInicio, LocalDate fechaFinal) throws Exception {
        Torneo t = buscarTorneoPorNombre(nombre);

        if (t != null) {
            throw new Exception("Ya existe un torneo con ese nombre");
        }

        int id = 1;
        if (!listTorneos.isEmpty()) {
            id = listTorneos.get(listTorneos.size() - 1).getIdTorneo() + 1;
        }

        listTorneos.add(new Torneo(id, nombre, temporada, fechaInicio, fechaFinal));
    }

  


    public Torneo buscarTorneoPorNombre(String nombre) {
        int i = 0;
        boolean encontrado = false;
        Torneo t = null;

        while (i < listTorneos.size() && !encontrado) {
            if (listTorneos.get(i).getNombre().equalsIgnoreCase(nombre)) {
                encontrado = true;
                t = listTorneos.get(i);
            } else {
                i++;
            }
        }
        return t;
    }
    
    public void eliminarTorneo(Torneo t) {
    	
    	this.listTorneos.remove(t);
    }

    // --- PARTIDOS ---
    public void registrarPartido(Torneo torneo, String temporada, LocalDate fecha, Equipo equipoLocal, Equipo equipoVisitante,
	    		String estadio	, int numeroFecha, int golesLocal, int golesVisitante) {
    	
    	int id = 1;
    	if(!listPartidos.isEmpty()) {
    	id = listPartidos.get(listPartidos.size() - 1 ).getIdPartido() +1;
    	}
    	
        listPartidos.add(new Partido(id, torneo,temporada, fecha, equipoLocal, equipoVisitante, estadio,numeroFecha,golesLocal,golesVisitante));
    }
    
	
    
    // quitar o eliminar partido de la lista 
    public void eliminarPartido(Partido p) {
    	
    	this.getListPartidos().remove(p);
    }


/// logica **********************************************************************************************

        
    public List<Ganador> generarGanadores(Torneo t, int numeroFecha) {
        List<Ganador> ganadores = new ArrayList<>();
        
        for (Partido p : listPartidos) {
            if (p.getTorneo().equals(t) && p.getNumeroFecha() == numeroFecha) {
                Equipo ganador = null;
                int goles = 0;

                if (p.getGolesLocal() > p.getGolesVisitante()) {
                    ganador = p.getEquipoLocal();
                    goles = p.getGolesLocal();
                } else if (p.getGolesVisitante() > p.getGolesLocal()) {
                    ganador = p.getEquipoVisitante();
                    goles = p.getGolesVisitante();
                }

                if (ganador != null) {
                    ganadores.add(new Ganador(numeroFecha, ganador, goles));
                }
            }
        }
        
        return ganadores;
    }


	public List<Partido> getListPartidos() {
		return listPartidos;
	}

	public void setListPartidos(List<Partido> listPartidos) {
		this.listPartidos = listPartidos;
	}

	public List<Ganador> getListGanadores() {
		return listGanadores;
	}

	public void setListGanadores(List<Ganador> listGanadores) {
		this.listGanadores = listGanadores;
	}

	//*************** estadisticas consultas por jugador 
    public List<EstadisticaJugador> estadisticasPorJugador(Jugador j) {
        List<EstadisticaJugador> resultado = new ArrayList<>();
        for (Partido p : listPartidos) {
            for (EstadisticaJugador e : p.getLstEstadisticas()) {
                if (e.getJugador().equals(j)) {
                    resultado.add(e);
                }
            }
        }
        return resultado;
    }

  // busquedas 
    
    // cu 5  
    public List<Entrenador> traerEntrenadoresPorTactica(String tactica) {
        List<Entrenador> resultado = new ArrayList<>();

        for (Entrenador e : listEntrenadores) {
            if (e.getEstrategiaFav().equalsIgnoreCase(tactica)) {
                resultado.add(e);
            }
        }

        return resultado;
    }
    // cu 6 
    public List<Jugador> traerJugadoresPorFechaNacimiento(LocalDate desde, LocalDate hasta) {
        List<Jugador> resultado = new ArrayList<>();

        for (Jugador j : listJugadores) {
            LocalDate fecha = j.getFechaNacimiento();
            if ((fecha.isEqual(desde) || fecha.isAfter(desde)) &&
                (fecha.isEqual(hasta) || fecha.isBefore(hasta))) {
                resultado.add(j);
            }
        }

        return resultado;
    }
    // cu 7 
    public List<Equipo> buscarEquiposFundadosAntes(LocalDate fecha) {
        List<Equipo> resultado = new ArrayList<>();

        for (Equipo eq : listEquipos) {
            if (eq.getFechaFundacion().isBefore(fecha)) {
                resultado.add(eq);
            }
        }

        return resultado;
    }

    // cu 10 
   public int calcularPuntosEquipo(Equipo equipo) {
       int puntos = 0;

       for (Partido p : listPartidos) {
           // Verificamos si el equipo participa en este partido
           if (p.getEquipoLocal().equals(equipo) || p.getEquipoVisitante().equals(equipo)) {
               int golesLocal = p.getGolesLocal();
               int golesVisitante = p.getGolesVisitante();

               if (p.getEquipoLocal().equals(equipo)) {
                   if (golesLocal > golesVisitante) puntos += 3;        // victoria
                   else if (golesLocal == golesVisitante) puntos += 1; // empate
               } else { // equipo es visitante
                   if (golesVisitante > golesLocal) puntos += 3;        // victoria
                   else if (golesVisitante == golesLocal) puntos += 1; // empate
               }
           }
       }

       return puntos;
   }
  




	// cu 11 
    public List<Posicion> generarTablaPosiciones(Torneo torneo) {
        List<Posicion> tabla = new ArrayList<>();

        int i = 0;
        while (i < torneo.getLstEquipo().size()) {
            Equipo e = torneo.getLstEquipo().get(i);
            int puntos = calcularPuntosEquipo(e);  // método que ya definimos
            tabla.add(new Posicion(e, puntos));
            i++;
        }

        // Ordenamos de mayor a menor puntaje usando Comparator
        Collections.sort(tabla, new Comparator<Posicion>() {
            @Override
            public int compare(Posicion p1, Posicion p2) {
                return p2.getPuntos() - p1.getPuntos();
            }
        });

        return tabla;
    }
	// 12
    public int calcularGolesJugador(Jugador jugador, Torneo torneo) {
        int totalGoles = 0;
        int i = 0;
        
        while (i < listPartidos.size()) {
            Partido p = listPartidos.get(i);
            
            // Solo consideramos partidos del torneo especificado
            if (p.getTorneo().equals(torneo)) {
                int j = 0;
                boolean encontrado = false;
                while (j < p.getLstEstadisticas().size() && !encontrado) {
                    EstadisticaJugador est = p.getLstEstadisticas().get(j);
                    if (est.getJugador().equals(jugador)) {
                        totalGoles += est.getGoles();
                        encontrado = true; // asumimos que cada jugador aparece solo una vez por partido
                    } else {
                        j++;
                    }
                }
            }
            i++;
        }
        
        return totalGoles;
    }

	//13
    
    public int calcularAsistenciasJugador(Jugador jugador, Torneo torneo) {
        int totalAsistencias = 0;
        int i = 0;

        while (i < listPartidos.size()) {
            Partido p = listPartidos.get(i);

            // Solo consideramos partidos del torneo especificado
            if (p.getTorneo().equals(torneo)) {
                int j = 0;
                boolean encontrado = false;

                while (j < p.getLstEstadisticas().size() && !encontrado) {
                    EstadisticaJugador est = p.getLstEstadisticas().get(j);

                    if (est.getJugador().equals(jugador)) {
                        totalAsistencias += est.getAsistencias();
                        encontrado = true; // cada jugador aparece una vez por partido
                    } else {
                        j++;
                    }
                }
            }

            i++;
        }

        return totalAsistencias;
    }
// 14
    public List<Goleador> generarTablaGoleadores(Torneo torneo) {
        List<Goleador> tabla = new ArrayList<>();

        // Recorremos todos los equipos del torneo
        for (Equipo e : torneo.getLstEquipo()) {
            // Recorremos todos los jugadores del equipo
            for (Jugador j : e.getLstJugadores()) {
                int goles = calcularGolesJugador(j, torneo);
                tabla.add(new Goleador(j, goles));
            }
        }

        // Ordenamos de mayor a menor por goles
        Collections.sort(tabla, new Comparator<Goleador>() {
            @Override
            public int compare(Goleador g1, Goleador g2) {
                return Integer.compare(g2.getGoles(), g1.getGoles());
            }
        });

        return tabla;
    }
	
    //cu 4 
    // lista de los equipos ganadores
    //utilizando una clase (Ganador, no se persiste es solo para generar reporte) con
    //fecha, el equipo ganador, cantidad de goles
	
	    public List<Ganador> traerGanadoresPorFecha(Torneo torneo, int numeroFecha) {
        List<Ganador> resultado = new ArrayList<>();
        for (Partido p : listPartidos) {
            if (p.getTorneo().equals(torneo) && p.getNumeroFecha() == numeroFecha) {
                Equipo ganador = null;
                int goles = 0;
                if (p.getGolesLocal() > p.getGolesVisitante()) {
                    ganador = p.getEquipoLocal();
                    goles = p.getGolesLocal();
                } else if (p.getGolesVisitante() > p.getGolesLocal()) {
                    ganador = p.getEquipoVisitante();
                    goles = p.getGolesVisitante();
                }
                if (ganador != null) {
                    resultado.add(new Ganador(numeroFecha, ganador, goles));
                }
            }
        }
        return resultado;
    }
	
	    // cu 9 
	    public Equipo equipoMayorAlturaPromedio(Torneo torneo) {
	        Equipo equipoMayor = null;
	        double maxAltura = 0.0;

	        for (Equipo e : torneo.getLstEquipo()) {
	            double alturaPromedio = e.calcularAlturaPromedio();
	            if (alturaPromedio > maxAltura) {
	                maxAltura = alturaPromedio;
	                equipoMayor = e;
	            }
	        }

	        return equipoMayor;
	    }

	    public List<Asistencia> generarTablaAsistidores(Torneo torneo) {
	        List<Asistencia> listaAsistencias = new ArrayList<>();

	        // Recorremos todos los equipos del torneo
	        for (Equipo e : torneo.getLstEquipo()) {
	            // Recorremos todos los jugadores del equipo
	            for (Jugador j : e.getLstJugadores()) {
	                int total = calcularAsistenciasJugador(j, torneo); // reutilizo metodo exi
	                listaAsistencias.add(new Asistencia(j, total)); // agregamos a la lista
	            }
	        }

	        // Ordenamos la lista de mayor a menor por asistencias
	        Collections.sort(listaAsistencias, (a1, a2) -> Integer.compare(a2.getAsistencias(), a1.getAsistencias()));

	        return listaAsistencias; // retornamos la lista de asistidores
	    }

	
	
	
	
	
	
	
	
}
