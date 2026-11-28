package Vista;

import Modelo.Casilla;
import Modelo.Tablero;

public class ConsolaVista {

    public void mostrarBienvenida() {
        System.out.println("          🎮  BUSCAMINAS  🎮         ");
        System.out.println("📋 Instrucciones:");
        System.out.println("• Ingresa coordenadas: LetraFila + NúmeroColumna (ej: A3)");
        System.out.println("• Para poner/quitar bandera: agrega B (ej: A3 B)");
        System.out.println("• Para salir y guardar: escribe SALIR\n");
    }

    public void mostrarTablero(Tablero tablero) {
        System.out.print("  ");
        for (int c = 1; c <= Tablero.COLUMNAS; c++) {
            System.out.print(c + " ");
        }
        System.out.println();

        for (int f = 0; f < Tablero.FILAS; f++) {
            System.out.print((char) ('A' + f) + " ");
            for (int c = 0; c < Tablero.COLUMNAS; c++) {
                Casilla casilla = tablero.getCasilla(f, c);
                
                if (!casilla.estaDescubierta()) {
                    System.out.print(casilla.tieneBandera() ? "B " : "- ");
                } else if (casilla.tieneMina()) {
                    System.out.print("X ");
                } else if (casilla.getMinasAdyacentes() == 0) {
                    System.out.print("V ");
                } else {
                    System.out.print(casilla.getMinasAdyacentes() + " ");
                }
            }
            System.out.println();
        }
    }
    
    public void mostrarMensaje(String mensaje) {
        System.out.println("\n" + mensaje + "\n");
    }

    public void pedirJugada() {
        System.out.print("👉 Ingresa tu jugada: ");
    }

    public void mostrarEstadisticas(String nombre, int ganadas, int perdidas) {
        System.out.println("\n📊 Estadísticas de " + nombre + ":");
        System.out.println("🏆 Partidas ganadas: " + ganadas);
        System.out.println("💔 Partidas perdidas: " + perdidas);
    }
}
