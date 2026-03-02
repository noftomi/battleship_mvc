package modelo;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Tablero implements Serializable {
    private Casilla[][] matriz;
    private ArrayList<Barco> flota;
    private final int FILAS = 10;
    private final int COLUMNAS = 10;

    public Tablero() {
        this.matriz = new Casilla[FILAS][COLUMNAS];
        this.flota = new ArrayList<>();
        inicializarTablero();
    }

    private void inicializarTablero() {
        for (int i = 0; i < FILAS; i++) {
            for (int j = 0; j < COLUMNAS; j++) {
                matriz[i][j] = new Casilla(i, j);
            }
        }
    }

    // Método para colocar un barco de forma segura
    public boolean colocarBarco(Barco barco, int filaInicio, int colInicio, boolean esHorizontal) {
        int tamaño = barco.getTamano();

        if (esHorizontal) {
            if (colInicio + tamaño > COLUMNAS)
                return false;

            for (int j = 0; j < tamaño; j++) {
                if (matriz[filaInicio][colInicio + j].isTieneBarco()) {
                    return false;
                }
            }
            for (int j = 0; j < tamaño; j++) {
                matriz[filaInicio][colInicio + j].setBarco(barco);
            }
        } else {
            if (filaInicio + tamaño > FILAS)
                return false;

            for (int i = 0; i < tamaño; i++) {
                if (matriz[filaInicio + i][colInicio].isTieneBarco()) {
                    return false;
                }
            }
            for (int i = 0; i < tamaño; i++) {
                matriz[filaInicio + i][colInicio].setBarco(barco);
            }
        }

        flota.add(barco);
        return true;
    }

    // Método para procesar un ataque
    public ResultadoDisparo recibirDisparo(int fila, int columna) {
        // Validar que el disparo no se salga de la matriz
        if (fila < 0 || fila >= FILAS || columna < 0 || columna >= COLUMNAS) {
            return ResultadoDisparo.FUERA_DE_LIMITES;
        }

        Casilla casillaObjetivo = matriz[fila][columna];
        return casillaObjetivo.recibirDisparo();
    }

    public void colocarBarcosAleatoriamente(List<Barco> barcosAColocar) {
        Random generador = new Random();

        for (Barco barco : barcosAColocar) {
            boolean colocadoConExito = false;

            // Seguirá intentando hasta que encuentre un hueco válido
            while (!colocadoConExito) {
                // Genera coordenadas al azar entre 0 y 9
                int filaAleatoria = generador.nextInt(10);
                int colAleatoria = generador.nextInt(10);

                // Genera un booleano al azar (true = horizontal, false = vertical)
                boolean orientacionAleatoria = generador.nextBoolean();

                colocadoConExito = colocarBarco(barco, filaAleatoria, colAleatoria, orientacionAleatoria);
            }
        }
    }

    public Casilla getCasilla(int fila, int columna) {
        return matriz[fila][columna];
    }

    public ArrayList<Barco> getFlota() {
        return flota;
    }
}