package test;

import java.time.LocalDate;
import java.util.List;

import modelo.Equipo;
import modelo.EstadisticaJugador;
import modelo.Goleador;
import modelo.Jugador;
import modelo.Partido;
import modelo.Posicion;
import modelo.SistemaNegocio;
import modelo.Torneo;

public class TestPrueba {

	public static void main(String[] args) {
		// TODO Esbozo de método generado automáticamente
		SistemaNegocio s = new SistemaNegocio();
		
		// agrego entrenadores -----------------------------------------------------------------------------------------------------
		
		try {
			s.agregarEntrenador("carlos","gomez","12345678",LocalDate.of(2000,02,10), "4 -4-2");   // equipo leones 	
			s.agregarEntrenador("luis","martinez","22345678",LocalDate.of(2002,07,20), "4 -3-3");  // tigres 
			s.agregarEntrenador("jorge","perez","32345678",LocalDate.of(1990,12,14), "3 -5-2"); // halcones 
			s.agregarEntrenador("andres","suarez","42345678",LocalDate.of(2001,03,18), "5 -3-2"); // lobos 
	
		} catch (Exception e) {
			// TODO Bloque catch generado automáticamente
			e.printStackTrace();
		}
		
		
		// agrego equipos ------------------------------------------------------------------------------------------------- 
		 
				 try {
					s.agregarEquipo("Leones",s.traerEntrenadorPorDni("12345678"),LocalDate.of(2010,01,01));
					s.agregarEquipo("Tigres", s.traerEntrenadorPorDni("22345678"), LocalDate.of(2012, 3, 15));
					s.agregarEquipo("Halcones", s.traerEntrenadorPorDni("32345678"), LocalDate.of(2015, 7, 20));
					s.agregarEquipo("Lobos", s.traerEntrenadorPorDni("42345678"), LocalDate.of(2013, 9, 5));
					
				} catch (Exception e) {
					// TODO Bloque catch generado automáticamente
					e.printStackTrace();
				}

		// agrego jugadores para el equipo de leones --- 1   -------------------------------------------------
		
		try {
			// nombre - apellido - fecha de nacimiento - nro camiseta - posicion - altura - peso 
			s.agregarJugador("juan","perez","11111111",LocalDate.of(2000,02,10),9,"delantero",1.80, 80);
			s.agregarJugador("martin","lopez","2222222",LocalDate.of(1998,06,12),7,"defensor",1.82, 81);
			s.agregarJugador("lucas","diaz","33333333",LocalDate.of(2001,04,18),4,"medio campista",1.75, 78);	
			s.agregarJugador("franco","ruiz","4444444",LocalDate.of(1999,11,03),5,"arquero",1.85, 82);
			s.agregarJugador("agustin","torres","5555555",LocalDate.of(2002,07,21),9,"delantero",1.78, 85);	
	
		} catch (Exception e) {
			// TODO Bloque catch generado automáticamente
			e.printStackTrace();
		}	
		// agrego jugadores para el equipo de tigres  --- 2 -------------------------------------------------------
		
		// Equipo Tigres
		try {
		    s.agregarJugador("Diego", "González", "11111141", LocalDate.of(1999, 2, 4), 1, "arquero", 1.83, 80);
		    s.agregarJugador("Nicolás", "Romero", "11111112", LocalDate.of(1997, 9, 10), 2, "defensor", 1.80, 78);
		    s.agregarJugador("Rodrigo", "Sosa", "11111113", LocalDate.of(2000, 12, 12), 3, "mediocampista", 1.74, 76);
		    s.agregarJugador("Matías", "Vera", "11111114", LocalDate.of(2002, 1, 5), 4, "delantero", 1.79, 79);
		    s.agregarJugador("Pablo", "Castro", "11111115", LocalDate.of(1998, 5, 22), 5, "defensor", 1.81, 80);
    
		} catch (Exception e) {
		    e.printStackTrace();
		}

		// Equipo Halcones
		try {
		    s.agregarJugador("Emiliano", "Cabrera", "11111116", LocalDate.of(1999, 3, 14), 1, "arquero", 1.86, 82);
		    s.agregarJugador("Javier", "Morales", "11111117", LocalDate.of(2001, 10, 19), 2, "defensor", 1.79, 78);
		    s.agregarJugador("Gonzalo", "Rivas", "11111118", LocalDate.of(2000, 8, 30), 3, "mediocampista", 1.77, 77);
		    s.agregarJugador("Lautaro", "Fernández", "11111119", LocalDate.of(2003, 2, 17), 4, "delantero", 1.83, 80);
		    s.agregarJugador("Mateo", "Blanco", "11111120", LocalDate.of(2002, 4, 23), 5, "mediocampista", 1.72, 74);
		} catch (Exception e) {
		    e.printStackTrace();
		}

		// Equipo Lobos
		try {
		    s.agregarJugador("Facundo", "Herrera", "11111121", LocalDate.of(1998, 12, 8), 1, "arquero", 1.84, 81);
		    s.agregarJugador("Ignacio", "Ramos", "11111122", LocalDate.of(1999, 9, 1), 2, "defensor", 1.80, 79);
		    s.agregarJugador("Tomás", "Benítez", "11111123", LocalDate.of(2000, 5, 15), 3, "mediocampista", 1.74, 75);
		    s.agregarJugador("Sebastián", "Luna", "11111124", LocalDate.of(2001, 7, 7), 4, "delantero", 1.81, 78);
		    s.agregarJugador("Enzo", "Correa", "11111125", LocalDate.of(2002, 3, 28), 5, "defensor", 1.78, 77);
		} catch (Exception e) {
		    e.printStackTrace();
		}

		
		 // agrego los jugadores a sus equipos 
		 
		 Equipo leones1 =  s.traerEquipo("Leones");
		 Equipo tigres2 =  s.traerEquipo("Tigres");
		 Equipo halcones3 =  s.traerEquipo("Halcones");
		 Equipo lobos4 =  s.traerEquipo("Lobos");
		 
		 Jugador l1 = s.traerJugadorPorDni("11111111");
		 Jugador l2 = s.traerJugadorPorDni("2222222");
		 Jugador l3 = s.traerJugadorPorDni("33333333");
		 Jugador l4 = s.traerJugadorPorDni("4444444");
		 Jugador l5 = s.traerJugadorPorDni("5555555");
		 /// armo el equipo de leones 
		 
		 System.out.println(" Equipo Leones "); 
		try {
			leones1.agregarJugador(l1);
			leones1.agregarJugador(l2);
			leones1.agregarJugador(l3);
			leones1.agregarJugador(l4);
			leones1.agregarJugador(l5);
			
			// Imprimir todos los jugadores del equipo
		    for (Jugador j : leones1.getLstJugadores()) {
		        System.out.println(j.getNombre() + " " + j.getApellido() + " – " 
		            + j.getPosicion() + " – altura " + j.getEstatura() + " – nacido " + j.getFechaNacimiento());
		    }
			
		} catch (Exception e) {
			// TODO Bloque catch generado automáticamente
			e.printStackTrace();
		}
		
		// Traigo los jugadores por su DNI del equipo tigre 
		Jugador t1 = s.traerJugadorPorDni("11111141");
		Jugador t2 = s.traerJugadorPorDni("11111112");
		Jugador t3 = s.traerJugadorPorDni("11111113");
		Jugador t4 = s.traerJugadorPorDni("11111114");
		Jugador t5 = s.traerJugadorPorDni("11111115");

		try {
		    // Agrego los jugadores al equipo
		    tigres2.agregarJugador(t1);
		    tigres2.agregarJugador(t2);
		    tigres2.agregarJugador(t3);
		    tigres2.agregarJugador(t4);
		    tigres2.agregarJugador(t5);

		    // Imprimo los jugadores del equipo
		    System.out.println("Equipo Tigres:");
		    for (Jugador j : tigres2.getLstJugadores()) {
		        if (j != null) {
		            System.out.println(j.getNombre() + " " + j.getApellido() + " – " 
		                + j.getPosicion() + " – altura " + j.getEstatura() + " – nacido " + j.getFechaNacimiento());
		        }
		    }
		    System.out.println("------------------------------");
		} catch (Exception e) {
		    e.printStackTrace();
		}

		
		// Traigo los jugadores por su DNI del equipo Halcones
		Jugador h1 = s.traerJugadorPorDni("11111116");
		Jugador h2 = s.traerJugadorPorDni("11111117");
		Jugador h3 = s.traerJugadorPorDni("11111118");
		Jugador h4 = s.traerJugadorPorDni("11111119");
		Jugador h5 = s.traerJugadorPorDni("11111120");

		try {
		    halcones3.agregarJugador(h1);
		    halcones3.agregarJugador(h2);
		    halcones3.agregarJugador(h3);
		    halcones3.agregarJugador(h4);
		    halcones3.agregarJugador(h5);

		    System.out.println("Equipo Halcones:");
		    for (Jugador j : halcones3.getLstJugadores()) {
		        if (j != null) {
		            System.out.println(j.getNombre() + " " + j.getApellido() + " – " 
		                + j.getPosicion() + " – altura " + j.getEstatura() + " – nacido " + j.getFechaNacimiento());
		        }
		    }
		    System.out.println("------------------------------");
		} catch (Exception e) {
		    e.printStackTrace();
		}

		// Traigo los jugadores por su DNI del equipo Lobos
		Jugador lo1 = s.traerJugadorPorDni("11111121");
		Jugador lo2 = s.traerJugadorPorDni("11111122");
		Jugador lo3 = s.traerJugadorPorDni("11111123");
		Jugador lo4 = s.traerJugadorPorDni("11111124");
		Jugador lo5 = s.traerJugadorPorDni("11111125");

		try {
		    lobos4.agregarJugador(lo1);
		    lobos4.agregarJugador(lo2);
		    lobos4.agregarJugador(lo3);
		    lobos4.agregarJugador(lo4);
		    lobos4.agregarJugador(lo5);

		    System.out.println("Equipo Lobos:");
		    for (Jugador j : lobos4.getLstJugadores()) {
		        if (j != null) {
		            System.out.println(j.getNombre() + " " + j.getApellido() + " – " 
		                + j.getPosicion() + " – altura " + j.getEstatura() + " – nacido " + j.getFechaNacimiento());
		        }
		    }
		    System.out.println("------------------------------");
		} catch (Exception e) {
		    e.printStackTrace();
		}
		
		//*******************************************************************************************************************
		 // Torneo 
		
		try {
			s.agregarTorneo("Torneo Clausura 2025","2025",LocalDate.of(2025,10,01), LocalDate.of(2025,10,14));
		} catch (Exception e) {
			// TODO Bloque catch generado automáticamente
			e.printStackTrace();
		}
		Torneo t001 = s.buscarTorneoPorNombre("Torneo Clausura 2025");
		t001.agregarEquipo(leones1);
		t001.agregarEquipo(tigres2);
		t001.agregarEquipo(halcones3);
		t001.agregarEquipo(lobos4);


		
		//******************************************************************************************************************
	     // PARTIDOS  --- > 6 TODOS CONTRA TODOS 
		
		

		try {
		    // Partido 1
		    s.registrarPartido(t001, "2025", LocalDate.of(2025,10,10), leones1, tigres2, "Estadio Leones", 1, 2, 1);
		    // Partido 2
		    s.registrarPartido(t001, "2025", LocalDate.of(2025,10,17), halcones3, lobos4, "Estadio Halcones", 2, 1, 1);
		    // Partido 3
		    s.registrarPartido(t001, "2025", LocalDate.of(2025,10,24), leones1, halcones3, "Estadio Leones", 3, 3, 0);
		    // Partido 4
		    s.registrarPartido(t001, "2025", LocalDate.of(2025,10,31), tigres2, lobos4, "Estadio Tigres", 4, 0, 2);
		    // Partido 5
		    s.registrarPartido(t001, "2025", LocalDate.of(2025,10,07), leones1, lobos4, "Estadio Leones", 5, 1, 3);
		    // Partido 6
		    s.registrarPartido(t001, "2025", LocalDate.of(2025,10,14), tigres2, halcones3, "Estadio Tigres", 6, 2, 2);

		} catch (Exception e) {
		    e.printStackTrace();
		}

		//******************************************************************************************************************
		// estadisticas partido 1

		
		Partido partido1 = null;

		for (Partido p : s.getListPartidos()) {
		    if (p.getTorneo().equals(t001) && p.getNumeroFecha() == 1 &&
		        p.getEquipoLocal().getNombre().equals("Leones") &&
		        p.getEquipoVisitante().getNombre().equals("Tigres")) {
		        partido1 = p;
		        break;
		    }
		}

		if (partido1 != null) {
		    partido1.agregarEstadistica(new EstadisticaJugador(1, 1, 0, 90, l1, partido1));
		    partido1.agregarEstadistica(new EstadisticaJugador(2, 1, 0, 85, l5, partido1));
		    partido1.agregarEstadistica(new EstadisticaJugador(3, 1, 0, 90, t4, partido1));
		} else {
		    System.out.println("No se encontró el partido 1");
		}
		//******************************************************************************************************************
				// estadisticas partido 2
		
		// Busco el partido 2
		Partido partido2 = null;

		for (Partido p : s.getListPartidos()) {
		    if (p.getTorneo().equals(t001) && p.getNumeroFecha() == 2 &&
		        p.getEquipoLocal().getNombre().equals("Halcones") &&
		        p.getEquipoVisitante().getNombre().equals("Lobos")) {
		        partido2 = p;
		        break;
		    }
		}

		if (partido2 != null) {
		    // Agrego estadísticas de los jugadores
		    partido2.agregarEstadistica(new EstadisticaJugador(4, 1, 0, 90, h4, partido2)); // Lautaro Fernández
		    partido2.agregarEstadistica(new EstadisticaJugador(5, 1, 0, 90, lo4, partido2)); // Sebastián Luna
		} else {
		    System.out.println("No se encontró el partido 2");
		}

		// Busco el partido 3
		Partido partido3 = null;

		for (Partido p : s.getListPartidos()) {
		    if (p.getTorneo().equals(t001) && p.getNumeroFecha() == 3 &&
		        p.getEquipoLocal().getNombre().equals("Leones") &&
		        p.getEquipoVisitante().getNombre().equals("Halcones")) {
		        partido3 = p;
		        break;
		    }
		}

		if (partido3 != null) {
		    // Agrego estadísticas de los jugadores
		    partido3.agregarEstadistica(new EstadisticaJugador(6, 2, 0, 90, l1, partido3)); // Juan Pérez
		    partido3.agregarEstadistica(new EstadisticaJugador(7, 1, 0, 90, l5, partido3)); // Agustín Torres
		} else {
		    System.out.println("No se encontró el partido 3");
		}

		// Busco el partido 4
		Partido partido4 = null;

		for (Partido p : s.getListPartidos()) {
		    if (p.getTorneo().equals(t001) && p.getNumeroFecha() == 4 &&
		        p.getEquipoLocal().getNombre().equals("Tigres") &&
		        p.getEquipoVisitante().getNombre().equals("Lobos")) {
		        partido4 = p;
		        break;
		    }
		}

		if (partido4 != null) {
		    // Agrego estadísticas de los jugadores
		    partido4.agregarEstadistica(new EstadisticaJugador(8, 1, 0, 90, lo4, partido4)); // Sebastián Luna
		    partido4.agregarEstadistica(new EstadisticaJugador(9, 1, 0, 90, lo5, partido4)); // Enzo Correa
		} else {
		    System.out.println("No se encontró el partido 4");
		}
		// Busco el partido 5
		Partido partido5 = null;

		for (Partido p : s.getListPartidos()) {
		    if (p.getTorneo().equals(t001) && p.getNumeroFecha() == 5 &&
		        p.getEquipoLocal().getNombre().equals("Leones") &&
		        p.getEquipoVisitante().getNombre().equals("Lobos")) {
		        partido5 = p;
		        break;
		    }
		}

		if (partido5 != null) {
		    // Agrego estadísticas de los jugadores
		    partido5.agregarEstadistica(new EstadisticaJugador(10, 1, 0, 90, l5, partido5)); // Agustín Torres (Leones)
		    partido5.agregarEstadistica(new EstadisticaJugador(11, 2, 0, 80, lo4, partido5)); // Sebastián Luna (Lobos)
		    partido5.agregarEstadistica(new EstadisticaJugador(12, 1, 0, 90, lo5, partido5)); // Enzo Correa (Lobos)
		} else {
		    System.out.println("No se encontró el partido 5");
		}
		// Busco el partido 6
		Partido partido6 = null;

		for (Partido p : s.getListPartidos()) {
		    if (p.getTorneo().equals(t001) && p.getNumeroFecha() == 6 &&
		        p.getEquipoLocal().getNombre().equals("Tigres") &&
		        p.getEquipoVisitante().getNombre().equals("Halcones")) {
		        partido6 = p;
		        break;
		    }
		}

		if (partido6 != null) {
		    // Agrego estadísticas de los jugadores
		    partido6.agregarEstadistica(new EstadisticaJugador(13, 1, 0, 80, t3, partido6)); // Rodrigo Sosa (Tigres)
		    partido6.agregarEstadistica(new EstadisticaJugador(14, 1, 0, 90, t4, partido6)); // Matías Vera (Tigres)
		    partido6.agregarEstadistica(new EstadisticaJugador(15, 1, 0, 85, h3, partido6)); // Gonzalo Rivas (Halcones)
		    partido6.agregarEstadistica(new EstadisticaJugador(16, 1, 0, 90, h4, partido6)); // Lautaro Fernández (Halcones)
		} else {
		    System.out.println("No se encontró el partido 6");
		}

		// posiciones 


		Torneo torneo = s.buscarTorneoPorNombre("Torneo Clausura 2025");
		List<Posicion> tablaPosiciones = s.generarTablaPosiciones(torneo);

		System.out.println("-------------- TABLA DE POSICIONES ---------------------------");
		System.out.println(String.format("%-12s %6s %6s %6s %6s %6s", "Equipo", "Pts", "PJ", "G", "E", "P"));

		for (Posicion pos : tablaPosiciones) {
		    Equipo e = pos.getEquipo();
		    int pts = pos.getPuntos();
		    int pj = 0, g = 0, ePart = 0, p = 0;

		    // Calcular partidos jugados, ganados, empatados, perdidos
		    for (Partido part : s.getListPartidos()) {
		        if (part.getEquipoLocal().equals(e) || part.getEquipoVisitante().equals(e)) {
		            pj++;
		            int golesEquipo = part.getEquipoLocal().equals(e) ? part.getGolesLocal() : part.getGolesVisitante();
		            int golesRival = part.getEquipoLocal().equals(e) ? part.getGolesVisitante() : part.getGolesLocal();

		            if (golesEquipo > golesRival) g++;
		            else if (golesEquipo == golesRival) ePart++;
		            else p++;
		        }
		    }

		    System.out.println(String.format("%-12s %6d %6d %6d %6d %6d", e.getNombre(), pts, pj, g, ePart, p));
		}

         
		
		// Generamos la tabla de goleadores
		List<Goleador> tablaGoleadores = s.generarTablaGoleadores(torneo);

		System.out.println("-------------- TABLA DE GOLEADORES ---------------------------");
		System.out.println(String.format("%-20s %6s", "Jugador", "Goles"));

		for (Goleador g : tablaGoleadores) {
		    String nombreJugador = g.getJugador().getNombre() + " " + g.getJugador().getApellido();
		    int goles = g.getGoles();
		    System.out.println(String.format("%-20s %6d", nombreJugador, goles));
		}



		
		
		
		
		
		
		

	}

}
