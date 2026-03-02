package modelo;

import java.io.Serializable;
import java.util.Stack;

public class Jugador implements Serializable {
    private String nombre;
    private Tablero tablero;
    private Stack<String> historialMovimientos;

    public Jugador(String nombre) {
        this.nombre = nombre;
        this.tablero = new Tablero();
        this.historialMovimientos = new Stack<>();
    }

    public void registrarMovimiento(int fila, int columna, ResultadoDisparo resultado) {
        String registro = "Fila " + fila + ", Col " + columna + ": " + resultado.toString();
        historialMovimientos.push(registro);
    }

    public String getNombre() {
        return nombre;
    }

    public Tablero getTablero() {
        return tablero;
    }

    public Stack<String> getHistorial() {
        return historialMovimientos;
    }
}