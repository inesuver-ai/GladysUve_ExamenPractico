package Controlador;

import Excepciones.CasillaDescubierta;
import Excepciones.CoordenadasInvalidas;
import Excepciones.MinaEncontrada;
import Modelo.Jugador;
import Modelo.Tablero;
import Persistencia.GestorPersistencia;
import Vista.ConsolaVista;
import java.util.Scanner;

public class JuegoControlador {
    private Tablero tablero;
    private ConsolaVista vista;
    private Jugador jugador;
    private Scanner scanner;
    private boolean juegoActivo;

    public JuegoControlador() {
        vista = new ConsolaVista();
        scanner = new Scanner(System.in);
    }

    public void iniciar() {
        vista.mostrarBienvenida();

        System.out.print("¿Cargar partida anterior? (S/N): ");
        String respuesta = scanner.nextLine().trim().toUpperCase();

        if (respuesta.equals("S")) {
            jugador = GestorPersistencia.cargarJugador();
        }

        if (jugador == null) {
            System.out.print("Ingresa tu nombre: ");
            String nombre = scanner.nextLine().trim();
            jugador = new Jugador(nombre);
        } else {
            System.out.println("¡Bienvenido de nuevo, " + jugador.getNombre() + "!");
            
            vista.mostrarEstadisticas(jugador.getNombre(), jugador.getPartidasGanadas(), jugador.getPartidasPerdidas());
        }
     
    
        boolean jugarOtraVez;
        do  {
            tablero = new Tablero();
            juegoActivo = true;
            System.out.println("\n🎮 ¡Nueva partida comenzada!");

            while (juegoActivo) {
                vista.mostrarTablero(tablero);
                vista.pedirJugada();
                String entrada = scanner.nextLine().trim().toUpperCase();

                if (entrada.equals("SALIR")) {
                    GestorPersistencia.guardarJugador(jugador);
                    juegoActivo = false;
                    break;
                }

                procesarJugada(entrada);

                if (tablero.verificarVictoria()) {
                    juegoActivo = false;
                    jugador.incrementarGanadas();
                    vista.mostrarTablero(tablero);
                    vista.mostrarMensaje("🎉 ¡FELICIDADES! ¡Has ganado, " + jugador.getNombre() + "! 🎉");
                }
            }

            if (juegoActivo == false) {
                System.out.print("¿Jugar otra partida? (S/N): ");
                jugarOtraVez = scanner.nextLine().trim().toUpperCase().equals("S");
            } else {
                jugarOtraVez = false;
            }

        } while (jugarOtraVez);

        vista.mostrarEstadisticas(jugador.getNombre(), jugador.getPartidasGanadas(), jugador.getPartidasPerdidas());
        GestorPersistencia.guardarJugador(jugador);
        System.out.println("👋 ¡Gracias por jugar!");
        scanner.close();
    }

    private void procesarJugada(String entrada) {
        try {
            boolean esBandera = entrada.endsWith(" B");
            String coordenadas = esBandera ? entrada.substring(0, entrada.length() - 2).trim() : entrada;

            if (coordenadas.length() < 2) {
                vista.mostrarMensaje("❌ Formato inválido. Ejemplos: A5, C3 B");
                return;
            }

            char letraFila = coordenadas.charAt(0);
            int fila = letraFila - 'A';
            int columna = Integer.parseInt(coordenadas.substring(1)) - 1;

            if (esBandera) {
                tablero.alternarBandera(fila, columna);
            } else {
                tablero.descubrirCasilla(fila, columna);
            }

        } catch (NumberFormatException e) {
            vista.mostrarMensaje("❌ Columna debe ser un número válido.");
        } catch (CoordenadasInvalidas | CasillaDescubierta e) {
            vista.mostrarMensaje("⚠️ " + e.getMessage());
        } catch (MinaEncontrada e) {
            juegoActivo = false;
            jugador.incrementarPerdidas();
            vista.mostrarTablero(tablero);
            vista.mostrarMensaje("💥 " + e.getMessage());
        }
    }
}
