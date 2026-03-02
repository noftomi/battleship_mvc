package modelo;

import java.io.Serializable;


//XXXX

public class Puntaje implements Serializable, Comparable<Puntaje> {
    private String nombre;
    private int tiempoUtilizado;

    public Puntaje(String nombre, int tiempoUtilizado) {
        this.nombre = nombre;
        this.tiempoUtilizado = tiempoUtilizado;
    }

    public String getNombre() { return nombre; }
    public int getTiempoUtilizado() { return tiempoUtilizado; }

    @Override
    public int compareTo(Puntaje otro) {
        return Integer.compare(this.tiempoUtilizado, otro.tiempoUtilizado);
    }
}