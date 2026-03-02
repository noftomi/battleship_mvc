package modelo;

import java.io.Serializable;

public class Casilla implements Serializable {
    private int fila;
    private int columna;
    private Barco barco;
    private boolean fueDisparada;

    public Casilla(int fila, int columna) {
        this.fila = fila;
        this.columna = columna;
        this.barco = null;
        this.fueDisparada = false;
    }

    public int getFila() {
        return fila;
    }

    public int getColumna() {
        return columna;
    }

    public boolean isTieneBarco() {
        return barco != null;
    }

    public Barco getBarco() {
        return barco;
    }

    public void setBarco(Barco barco) {
        this.barco = barco;
    }

    public boolean isFueDisparada() {
        return fueDisparada;
    }

    public ResultadoDisparo recibirDisparo() {
        if (fueDisparada) {
            return ResultadoDisparo.YA_DISPARADA;
        }

        fueDisparada = true;

        if (barco != null) {
            barco.recibirImpacto();
            if (barco.isHundido()) {
                return ResultadoDisparo.HUNDIDO;
            }
            return ResultadoDisparo.IMPACTO;
        }

        return ResultadoDisparo.AGUA;
    }
}