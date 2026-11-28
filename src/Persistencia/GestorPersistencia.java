package Persistencia;

import Modelo.Jugador;
import java.io.*;

public class GestorPersistencia {
    private static final String ARCHIVO_JUGADOR = "datos_jugador.dat";

    public static void guardarJugador(Jugador jugador) {
        try (ObjectOutputStream salida = new ObjectOutputStream(new FileOutputStream(ARCHIVO_JUGADOR))) {
            salida.writeObject(jugador);
            System.out.println("✅ Datos guardados correctamente.");
        } catch (IOException e) {
            System.err.println("❌ Error al guardar: " + e.getMessage());
        }
    }

    public static Jugador cargarJugador() {
        File archivo = new File(ARCHIVO_JUGADOR);
        if (!archivo.exists()) {
            return null;
        }

        try (ObjectInputStream entrada = new ObjectInputStream(new FileInputStream(ARCHIVO_JUGADOR))) {
            return (Jugador) entrada.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("❌ Error al cargar: " + e.getMessage());
            return null;
        }
    }
}
