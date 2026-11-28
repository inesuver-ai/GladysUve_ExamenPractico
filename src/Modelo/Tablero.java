package Modelo;

import Excepciones.CasillaDescubierta;
import Excepciones.CoordenadasInvalidas;
import Excepciones.MinaEncontrada;

import java.util.Random;

public class Tablero {
    public static final int FILAS = 10;
    public static final int COLUMNAS = 10;
    public static final int TOTAL_MINAS = 10;

    private Casilla[][] casillas;

    public Tablero() {
        casillas = new Casilla[FILAS][COLUMNAS];
        for (int i = 0; i < FILAS; i++) {
            for (int j = 0; j < COLUMNAS; j++) {
                casillas[i][j] = new Casilla();
            }
        }
        colocarMinas();
        calcularMinasAdyacentes();
    }

    private void colocarMinas() {
        Random random = new Random();
        int minasColocadas = 0;
        while (minasColocadas < TOTAL_MINAS) {
            int fila = random.nextInt(FILAS);
            int columna = random.nextInt(COLUMNAS);
            if (!casillas[fila][columna].tieneMina()) {
                casillas[fila][columna].ponerMina();
                minasColocadas++;
            }
        }
    }

    private void calcularMinasAdyacentes() {
        for (int i = 0; i < FILAS; i++) {
            for (int j = 0; j < COLUMNAS; j++) {
                if (!casillas[i][j].tieneMina()) {
                    casillas[i][j].setMinasAdyacentes(contarMinasVecinas(i, j));
                }
            }
        }
    }

    private int contarMinasVecinas(int fila, int columna) {
        int contador = 0;
        for (int i = -1; i <= 1; i++) {
            for (int j = -1; j <= 1; j++) {
                int nuevaFila = fila + i;
                int nuevaColumna = columna + j;
                if (nuevaFila >= 0 && nuevaFila < FILAS && nuevaColumna >= 0 && nuevaColumna < COLUMNAS) {
                    if (casillas[nuevaFila][nuevaColumna].tieneMina()) {
                        contador++;
                    }
                }
            }
        }
        return contador;
    }

    public void descubrirCasilla(int fila, int columna)
            throws CoordenadasInvalidas, CasillaDescubierta, MinaEncontrada {

        if (fila < 0 || fila >= FILAS || columna < 0 || columna >= COLUMNAS) {
            throw new CoordenadasInvalidas("Coordenadas fuera del tablero.");
        }

        Casilla casilla = casillas[fila][columna];

        if (casilla.estaDescubierta()) {
            throw new CasillaDescubierta("Esta casilla ya ha sido descubierta.");
        }

        if (casilla.tieneBandera()) {
            return;
        }

        casilla.descubrir();

        if (casilla.tieneMina()) {
            throw new MinaEncontrada("¡Has encontrado una mina! 💥");
        }

        if (casilla.getMinasAdyacentes() == 0) {
            descubrirVecinas(fila, columna);
        }
    }

    private void descubrirVecinas(int fila, int columna) {
        for (int i = -1; i <= 1; i++) {
            for (int j = -1; j <= 1; j++) {
                int nuevaFila = fila + i;
                int nuevaColumna = columna + j;
                if (nuevaFila >= 0 && nuevaFila < FILAS && nuevaColumna >= 0 && nuevaColumna < COLUMNAS) {
                    try {
                        if (!casillas[nuevaFila][nuevaColumna].estaDescubierta()) {
                            descubrirCasilla(nuevaFila, nuevaColumna);
                        }
                    } catch (Exception e) {
                    }
                }
            }
        }
    }

    public void alternarBandera(int fila, int columna) throws CoordenadasInvalidas {
        if (fila < 0 || fila >= FILAS || columna < 0 || columna >= COLUMNAS) {
            throw new CoordenadasInvalidas("Coordenadas inválidas.");
        }
        casillas[fila][columna].alternarBandera();
    }

    public Casilla getCasilla(int fila, int columna) {
        return casillas[fila][columna];
    }

    public boolean verificarVictoria() {
        int celdasSegurasDescubiertas = 0;
        for (int i = 0; i < FILAS; i++) {
            for (int j = 0; j < COLUMNAS; j++) {
                if (!casillas[i][j].tieneMina() && casillas[i][j].estaDescubierta()) 
                    celdasSegurasDescubiertas++;
                }
            }
        
        return celdasSegurasDescubiertas == (FILAS * COLUMNAS - TOTAL_MINAS);
    }
}
