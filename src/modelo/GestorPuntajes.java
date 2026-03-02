package modelo;

import java.io.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class GestorPuntajes {
    private static final String ARCHIVO = "mejores_tiempos.dat";

    public static void guardarPuntaje(Puntaje nuevoPuntaje) {
        List<Puntaje> puntajes = cargarPuntajes();
        puntajes.add(nuevoPuntaje);
        Collections.sort(puntajes); // Ordena de menor a mayor tiempo

        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(ARCHIVO))) {
            oos.writeObject(puntajes);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static List<Puntaje> cargarPuntajes() {
        File archivo = new File(ARCHIVO);
        if (!archivo.exists()) return new ArrayList<>();

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(ARCHIVO))) {
            return (List<Puntaje>) ois.readObject();
        } catch (Exception e) {
            return new ArrayList<>();
        }
    }
}