package test;

import java.time.LocalDate;
import java.util.List;

import modelo.*; /// importa todas las clases del paquete modelo 


public class Test {

    public static void main(String[] args) {

        // --- ️ Crear el sistema ---
        SistemaNegocio s = new SistemaNegocio();

        // ---  Crear jugadores ---
        
        System.out.println("test cu 1 ");
        System.out.println("1) jugadores -----------------");
        
        try {
        	
			s.agregarJugador("pablo","perez","25444411",LocalDate.of(1990,01,19),11,"delantero",1.75,85);
			s.agregarJugador("lautaro","martinez","42144712",LocalDate.of(1998,03,10),22,"delantero",1.71,81);
			s.agregarJugador("leonel","messi","43474971",LocalDate.of(1988,03,10),10,"capitan",1.71,84);
			s.agregarJugador("mauro","acardi","47689774",LocalDate.of(1984,01,14),14,"capitan",1.91,84);		
			  for (Jugador j : s.getListJugadores()) {
	                System.out.println(j);
	            }
			
		} catch (Exception e) {
			// TODO Bloque catch generado automáticamente
			e.printStackTrace();
		}
   
     // ---  Crear entrenadores ---
        
        System.out.println("2) entrenadores -----------------");
        
        try {
			s.agregarEntrenador("marcelo","gallardo","45788412",LocalDate.of(1984,10,19),"contraataque");
			s.agregarEntrenador("gustavo","costas","18784413",LocalDate.of(1984,10,19),"ataque");
			s.agregarEntrenador("pedro","troglio","28796414",LocalDate.of(1974,11,14),"ataque");
			
			 for (Entrenador e : s.getListEntrenadores()) {
	                System.out.println(e);
	            }
		} catch (Exception e) {
			// TODO Bloque catch generado automáticamente
			e.printStackTrace();
		}
        
     // ---  Crear equipos  --- 
        
        System.out.println("3) equipos -----------------");
        try {
            Entrenador gallardo = s.traerEntrenadorPorDni("45788412");
            s.agregarEquipo("River Plate", gallardo, LocalDate.of(1901,5,25));
            
            Entrenador troglio = s.traerEntrenadorPorDni("28796414");
            s.agregarEquipo("banfield", troglio, LocalDate.of(1896,01,25));

            Entrenador costas = s.traerEntrenadorPorDni("18784413");
            s.agregarEquipo("Racing Club", costas, LocalDate.of(1903,3,25));

            for (Equipo e : s.getListEquipos()) {
                System.out.println(e);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        System.out.println("4) agregamos jugadores a equipos -----------------");
       
        
        Equipo river = s.traerEquipo("River Plate");       // traemos el equipo River Plate
        Equipo racing = s.traerEquipo("racing club");
        Equipo banfield = s.traerEquipo("banfield");
        

        try {
        	
            river.agregarJugador(s.traerJugadorPorDni("25444411")); // Pablo Pérez
            banfield.agregarJugador(s.traerJugadorPorNro(10)); // messi
            banfield.agregarJugador(s.traerJugadorPorNro(14)); // mauro
            racing.agregarJugador(s.traerJugadorPorDni("42144712")); // Lautaro Martínez
            
            System.out.println(s.getListEquipos());
            
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        System.out.println("5) agregamos torneos -----------------");
        
        try {
        	s.agregarTorneo("Copa Libertadores", "Verano", LocalDate.of(2025,3,1), LocalDate.of(2025,6,30));
        	s.agregarTorneo("Copa Argentina", "Invierno", LocalDate.of(2025,7,1), LocalDate.of(2025,10,30));
        	s.agregarTorneo("Superliga", "Otoño", LocalDate.of(2025,3,1), LocalDate.of(2025,12,15));
        	
        	  for (Torneo j : s.getListTorneos()) {
	                System.out.println(j);
	            }
        	
        } catch (Exception e) {
        	System.out.println(e.getMessage());
        }
        
        System.out.println("6) agregamos equipos a torneos -----------------");

        Torneo libertadores = s.buscarTorneoPorNombre("Copa Libertadores");
        Torneo argentina = s.buscarTorneoPorNombre("Copa Argentina");
        Torneo superliga = s.buscarTorneoPorNombre("Superliga");

     // Ejemplo: mismos equipos participan en distintos torneos
        libertadores.agregarEquipo(river);
        libertadores.agregarEquipo(racing);
        libertadores.agregarEquipo(banfield);

        argentina.agregarEquipo(river);
        argentina.agregarEquipo(banfield);

        superliga.agregarEquipo(racing);
        superliga.agregarEquipo(banfield);
        
        System.out.println(s.getListTorneos());

        
        System.out.println("7) registro de partidos -----------------");
        
     // ----------------- REGISTRO DE PARTIDOS -----------------

     // Partido 1: River vs Banfield
     s.registrarPartido(libertadores, "2025", LocalDate.of(2025,3,10), river, banfield, "Monumental", 1, 2, 1);
     Partido partido1 = s.getListPartidos().get(0);

     // Estadísticas partido 1
     partido1.agregarEstadistica(new EstadisticaJugador(1, 2, 1, 90, s.traerJugadorPorDni("25444411"), partido1)); // Pablo Pérez
     partido1.agregarEstadistica(new EstadisticaJugador(2, 1, 0, 90, s.traerJugadorPorDni("43474971"), partido1)); // Messi
     partido1.agregarEstadistica(new EstadisticaJugador(3, 1, 2, 85, s.traerJugadorPorDni("42144712"), partido1)); // Lautaro Martínez
     partido1.agregarEstadistica(new EstadisticaJugador(4, 0, 1, 90, s.traerJugadorPorDni("47689774"), partido1)); // Mauro Acardi

     // Partido 2: River vs Racing
     s.registrarPartido(libertadores, "2025", LocalDate.of(2025,3,15), river, racing, "Monumental", 2, 3, 2);
     Partido partido2 = s.getListPartidos().get(1);

     // Estadísticas partido 2
     partido2.agregarEstadistica(new EstadisticaJugador(5, 1, 1, 90, s.traerJugadorPorDni("25444411"), partido2)); // Pablo Pérez
     partido2.agregarEstadistica(new EstadisticaJugador(6, 2, 1, 90, s.traerJugadorPorDni("42144712"), partido2)); // Lautaro Martínez

     // Partido 3: Banfield vs Racing
     s.registrarPartido(libertadores, "2025", LocalDate.of(2025,3,20), banfield, racing, "Florencio Sola", 3, 0, 1);
     Partido partido3 = s.getListPartidos().get(2);

     // Estadísticas partido 3
     partido3.agregarEstadistica(new EstadisticaJugador(7, 1, 0, 90, s.traerJugadorPorNro(10), partido3)); // Messi
     partido3.agregarEstadistica(new EstadisticaJugador(8, 0, 1, 90, s.traerJugadorPorDni("42144712"), partido3)); // Lautaro Martínez
     partido3.agregarEstadistica(new EstadisticaJugador(9, 0, 0, 90, s.traerJugadorPorNro(14), partido3)); // Mauro Acardi

     // Imprimir partidos y estadísticas
     
     for (Partido p : s.getListPartidos()) {
         System.out.println("\n" + p);
         for (EstadisticaJugador est : p.getLstEstadisticas()) {
             System.out.println(est);
         }
     }

     System.out.println("8) registramos más partidos y estadísticas -----------------");

  // PARTIDO 2: Racing vs River
  s.registrarPartido(libertadores, "2025", LocalDate.of(2025, 3, 15), racing, river, "Racing", 2, 1, 1);
  Partido partido21 = s.getListPartidos().get(1);
  partido21.agregarEstadistica(new EstadisticaJugador(3, 1, 0, 90, s.traerJugadorPorDni("42144712"), partido21)); // Lautaro
  partido21.agregarEstadistica(new EstadisticaJugador(4, 0, 1, 90, s.traerJugadorPorDni("25444411"), partido21)); // Pablo Pérez

  // PARTIDO 3: Banfield vs Racing
  s.registrarPartido(libertadores, "2025", LocalDate.of(2025, 3, 20), banfield, racing, "Florencio Sola", 3, 0, 3);
  Partido partido31 = s.getListPartidos().get(2);
  partido31.agregarEstadistica(new EstadisticaJugador(5, 2, 0, 90, s.traerJugadorPorNro(10), partido31)); // Messi
  partido31.agregarEstadistica(new EstadisticaJugador(6, 1, 1, 90, s.traerJugadorPorDni("42144712"), partido31)); // Lautaro

  // PARTIDO 4: River vs Banfield
  s.registrarPartido(libertadores, "2025", LocalDate.of(2025, 3, 25), river, banfield, "Monumental", 4, 3, 2);
  Partido partido4 = s.getListPartidos().get(3);
  partido4.agregarEstadistica(new EstadisticaJugador(7, 2, 1, 90, s.traerJugadorPorDni("25444411"), partido4)); // Pablo Pérez
  partido4.agregarEstadistica(new EstadisticaJugador(8, 1, 0, 90, s.traerJugadorPorNro(14), partido4)); // Mauro
  
  for (Partido p : s.getListPartidos()) {
      System.out.println("\n" + p);
      for (EstadisticaJugador est : p.getLstEstadisticas()) {
          System.out.println(est);
      }
  }

  System.out.println("-------------------------------------------------------------------------------");
  System.out.println("------------------------------- casos de uso ----------------------------------");
  System.out.println("------------------------------- -----------------------------------------------");
  
  System.out.println(" calculamos ganadores por fecha - CU 4   -----------------");
  List<Ganador> ganadores = s.traerGanadoresPorFecha(libertadores, 3);
  for (Ganador g : ganadores) {
      System.out.println(g);
  }
  
  System.out.println("CU 5 BUSCO ENTRENADORES POR TACTICA ----");  
  List<Entrenador> TacticasEntrenador = s.traerEntrenadoresPorTactica("ataque");
  
  for(Entrenador e: TacticasEntrenador) {
	  System.out.println(e);
  }
  
  System.out.println("CU 6 BUSCO JUGADORES POR FECHA DE NACIMIENTO ----");  
  List<Jugador> juPorFeNa = s.traerJugadoresPorFechaNacimiento(LocalDate.of(1980,04,11),LocalDate.of(1990,04,11));
  
  for(Jugador j: juPorFeNa) {
	  System.out.println(j);
  }
  
  System.out.println("CU 7 BUSCO EQUIPOS POR FECHA DE FUNDACION ----");  
  List<Equipo> porFeFun = s.buscarEquiposFundadosAntes(LocalDate.of(1900,04,11));
  
  for(Equipo e : porFeFun) {
	  System.out.println(e);
  }

  System.out.println("CU 8 CALCULAR ALTURA PROMEDIO DE EQUIPO----");  
  double alturaPromedio = banfield.calcularAlturaPromedio();
  System.out.println("la altura promedio del equipo "+banfield+"\n es: "+alturaPromedio);
  
        
  System.out.println("CU 9 CALCULAR MAYOR ALTURA PROMEDIO DE EQUIPO----");        
        
   System.out.println(s.equipoMayorAlturaPromedio(superliga)+" promedio : "+s.equipoMayorAlturaPromedio(superliga).calcularAlturaPromedio());     
   
   System.out.println("CU 10 CALCULAR PUNTOS DE EQUIPO ----");  
   
   System.out.println("racing club : "+s.calcularPuntosEquipo(racing));
   System.out.println("river plate : "+s.calcularPuntosEquipo(river));
   System.out.println("banfield : "+s.calcularPuntosEquipo(banfield));
        
   System.out.println("CU 11 TABLA DE POSICIONES  ----"); 
    
   List<Posicion> posiciones = s.generarTablaPosiciones(libertadores);
   
   for(Posicion p : posiciones) {
	   System.out.println(p);
   }
        
   System.out.println("CU 12 CALCULO DE GOLES POR JUGADOR ----");     
   // busco la cantidad de goles de tal jugador en dicho torneo... 
   
   Jugador jugador = s.traerJugadorPorNro(22);
   int totalGoles = s.calcularGolesJugador(jugador, libertadores);
   System.out.println("Total de goles de " + jugador.getNombre() + " " + jugador.getApellido() + " = " + totalGoles);
   
   System.out.println("CU 13 CALCULO LA ASISTENCIA POR JUGADOR ----");     

   int totalAsistencia = s.calcularAsistenciasJugador(jugador, libertadores);
   System.out.println("Total de asistencia de " + jugador.getNombre() + " " + jugador.getApellido() + " = " + totalAsistencia);
   
   System.out.println("CU 14 TABLA DE GOLEADORES ----");  
   List <Goleador > goleadores = s.generarTablaGoleadores(libertadores);
   
   for(Goleador g : goleadores) {
	   System.out.println(g);
   }
  
   System.out.println("CU 15 TABLA DE ASISTIDORES ----");  
   List <Asistencia> asistidores = s.generarTablaAsistidores(libertadores);
   
   for(Asistencia a : asistidores) {
	   System.out.println(a);
   }
   
   
   
   
   
   
   
   
   
        
        
    }
}

