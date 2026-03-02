package controlador;

import modelo.Juego;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

public class GestorPartidas {

    private static final String ARCHIVO_GUARDADO = "save_tactico.dat";

    public boolean guardarPartida(Juego modelo) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(ARCHIVO_GUARDADO))) {
            oos.writeObject(modelo);
            return true;
        } catch (Exception ex) {
            System.err.println("Error al guardar: " + ex.getMessage());
            return false;
        }
    }

    public boolean cargarPartida(ControladorPrincipal coordinador) {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(ARCHIVO_GUARDADO))) {
            Juego modeloCargado = (Juego) ois.readObject();
            coordinador.cargarPartidaExitosa(modeloCargado);
            return true;
        } catch (Exception ex) {
            System.err.println("Error al cargar: " + ex.getMessage());
            return false;
        }
    }
}
