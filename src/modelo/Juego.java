package modelo;

import java.io.Serializable;
import java.util.ArrayList;

public class Juego implements Serializable {
    private Jugador jugador1;
    private Jugador enemigo; // Puede ser la PC u otro jugador
    private boolean turnoJugador1;
    private int tiempoRestante = 180;

    public Juego(String nombreJugador) {
        this.jugador1 = new Jugador(nombreJugador);
        this.enemigo = new Jugador("Computadora");
        this.turnoJugador1 = true;

        ArrayList<Barco> flotaEnemiga = new ArrayList<>();
        flotaEnemiga.add(new Barco(4));
        flotaEnemiga.add(new Barco(3));
        flotaEnemiga.add(new Barco(3));
        flotaEnemiga.add(new Barco(2));

        this.enemigo.getTablero().colocarBarcosAleatoriamente(flotaEnemiga);
    }

    private int contarAciertos(Jugador victima) {
        int aciertos = 0;
        Tablero tablero = victima.getTablero();
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                Casilla c = tablero.getCasilla(i, j);
                if (c.isTieneBarco() && c.isFueDisparada()) {
                    aciertos++;
                }
            }
        }
        return aciertos;
    }

    public boolean hayAniquilacion() {
        return contarAciertos(enemigo) == 12 || contarAciertos(jugador1) == 12;
    }

    public boolean ganoJugador1PorPuntos() {
        return contarAciertos(enemigo) > contarAciertos(jugador1);
    }

    public boolean ganoEnemigoPorPuntos() {
        return contarAciertos(jugador1) > contarAciertos(enemigo);
    }

    public int getPuntosJugador1() {
        return contarAciertos(enemigo);
    }

    public int getPuntosEnemigo() {
        return contarAciertos(jugador1);
    }

    public boolean ganoJugador1() {
        return contarAciertos(enemigo) == 12;
    }

    public void cambiarTurno() {
        this.turnoJugador1 = !this.turnoJugador1;
    }

    public int getTiempoRestante() {
        return tiempoRestante;
    }

    public void setTiempoRestante(int tiempoRestante) {
        this.tiempoRestante = tiempoRestante;
    }

    public Jugador getJugador1() {
        return jugador1;
    }

    public Jugador getEnemigo() {
        return enemigo;
    }

    public boolean isTurnoJugador1() {
        return turnoJugador1;
    }
}