package modelo;
import java.io.Serializable;

public class Barco implements Serializable {
    private int tamano;
    private int impactos;
    private boolean hundido;

    public Barco(int tamano) {
        this.tamano = tamano;
        this.impactos = 0;
        this.hundido = false;
    }

    public void recibirImpacto() {
        this.impactos++;
        if (this.impactos >= this.tamano) {
            this.hundido = true;
        }
    }

    public int getTamano() { return tamano; }
    public boolean isHundido() { return hundido; }
}