package controlador;

import modelo.GestorPuntajes;
import modelo.Juego;
import modelo.Puntaje;
import modelo.ResultadoDisparo;
import vista.VentanaJuego;
import javax.swing.Timer;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.Random;

public class ControladorJuego {
    private ControladorPrincipal coordinador;
    private VentanaJuego vistaJuego;
    private GestorPartidas gestorPartidas;
    private Timer temporizador;

    public ControladorJuego(ControladorPrincipal coordinador) {
        this.coordinador = coordinador;
        this.vistaJuego = new VentanaJuego();
        this.gestorPartidas = new GestorPartidas();
        inicializarEventos();
    }

    private void inicializarEventos() {
        vistaJuego.asignarEventosEnemigo(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String[] coordenadas = e.getActionCommand().split(",");
                procesarDisparo(Integer.parseInt(coordenadas[0]), Integer.parseInt(coordenadas[1]));
            }
        });

        vistaJuego.asignarEventoGuardar(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (gestorPartidas.guardarPartida(coordinador.getModeloActual())) {
                    vistaJuego.escribirEnConsola(">>> PARTIDA GUARDADA EXITOSAMENTE.");
                } else {
                    vistaJuego.escribirEnConsola(">>> ERROR AL GUARDAR LA PARTIDA.");
                }
            }
        });

        vistaJuego.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                if (vistaJuego.pedirConfirmacionSalida()) {
                    System.exit(0);
                }
            }
        });
    }

    public void iniciarCombate() {
        vistaJuego.limpiarTableros();
        vistaJuego.limpiarConsola();

        dibujarTableroAliado();

        vistaJuego.setVisible(true);
        vistaJuego.escribirEnConsola(">>> FLOTA ALIADA EN POSICIÓN. INICIANDO COMBATE...");
        iniciarReloj();
    }

    public void iniciarPartidaCargada() {
        Juego modelo = coordinador.getModeloActual();

        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                modelo.Casilla casillaGuardada = modelo.getEnemigo().getTablero().getCasilla(i, j);
                if (casillaGuardada.isFueDisparada()) {
                    if (casillaGuardada.isTieneBarco()) {
                        vistaJuego.actualizarCeldaEnemiga(i, j, ResultadoDisparo.IMPACTO);
                    } else {
                        vistaJuego.actualizarCeldaEnemiga(i, j, ResultadoDisparo.AGUA);
                    }
                } else {
                    vistaJuego.limpiarCeldaEnemiga(i, j);
                }

                modelo.Casilla casillaAliada = modelo.getJugador1().getTablero().getCasilla(i, j);

                if (casillaAliada.isTieneBarco() && !casillaAliada.isFueDisparada()) {
                    vistaJuego.pintarCasillaBarcoAliado(i, j);
                }

                if (casillaAliada.isFueDisparada()) {
                    vistaJuego.actualizarCeldaJugador(i, j,
                            casillaAliada.isTieneBarco() ? ResultadoDisparo.IMPACTO : ResultadoDisparo.AGUA);
                } else if (!casillaAliada.isTieneBarco()) {
                    vistaJuego.limpiarCeldaAliada(i, j);
                }
            }
        }

        vistaJuego.setVisible(true);
        vistaJuego.escribirEnConsola(">>> PARTIDA CARGADA EXITOSAMENTE.");
        iniciarReloj();
    }

    private void dibujarTableroAliado() {
        Juego modelo = coordinador.getModeloActual();
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                if (modelo.getJugador1().getTablero().getCasilla(i, j).isTieneBarco()) {
                    vistaJuego.pintarCasillaBarcoAliado(i, j);
                }
            }
        }
    }

    private void iniciarReloj() {
        if (temporizador != null && temporizador.isRunning())
            temporizador.stop();

        temporizador = new Timer(1000, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Juego modelo = coordinador.getModeloActual();
                int t = modelo.getTiempoRestante();
                if (t > 0) {
                    t--;
                    modelo.setTiempoRestante(t);
                    int minutos = t / 60;
                    int segundos = t % 60;
                    vistaJuego.actualizarReloj(String.format("%02d:%02d", minutos, segundos));
                } else {
                    temporizador.stop();
                    vistaJuego.mostrarVictoria(generarMensajePuntos(modelo));
                    System.exit(0);
                }
            }
        });
        temporizador.start();
    }

    private String generarMensajePuntos(Juego modelo) {
        String base = "¡TIEMPO AGOTADO!\n\nTus aciertos: " + modelo.getPuntosJugador1() +
                "\nAciertos Enemigo: " + modelo.getPuntosEnemigo() + "\n\n";

        if (modelo.ganoJugador1PorPuntos())
            return base + "¡GANASTE POR PUNTOS TÁCTICOS!";
        if (modelo.ganoEnemigoPorPuntos())
            return base + "PERDISTE. LA COMPUTADORA FUE MÁS PRECISA.";
        return base + "¡EMPATE! AMBOS RADARES SUFRIERON EL MISMO DAÑO.";
    }

    private void procesarDisparo(int fila, int columna) {
        Juego modelo = coordinador.getModeloActual();
        ResultadoDisparo resultado = modelo.getEnemigo().getTablero().recibirDisparo(fila, columna);
        modelo.getJugador1().registrarMovimiento(fila, columna, resultado);

        vistaJuego.actualizarCeldaEnemiga(fila, columna, resultado);
        vistaJuego.escribirEnConsola("> [" + fila + "," + columna + "] " + obtenerTextoConsola(resultado));

        if (resultado != ResultadoDisparo.YA_DISPARADA && resultado != ResultadoDisparo.FUERA_DE_LIMITES) {
            turnoEnemigo();
        }

        verificarFinDeJuego();
    }

    private String obtenerTextoConsola(ResultadoDisparo r) {
        switch (r) {
            case AGUA:
                return "AGUA";
            case IMPACTO:
                return "¡IMPACTO CONFIRMADO!";
            case HUNDIDO:
                return "¡NAVE ENEMIGA DESTRUIDA!";
            case YA_DISPARADA:
                return "COORDENADA PREVIAMENTE ATACADA";
            default:
                return "ERROR DE COORDENADAS";
        }
    }

    private void turnoEnemigo() {
        Juego modelo = coordinador.getModeloActual();
        Random rand = new Random();
        boolean disparoValido = false;
        while (!disparoValido) {
            int filaE = rand.nextInt(10);
            int colE = rand.nextInt(10);
            modelo.Casilla casillaObj = modelo.getJugador1().getTablero().getCasilla(filaE, colE);

            if (!casillaObj.isFueDisparada()) {
                ResultadoDisparo resultado = modelo.getJugador1().getTablero().recibirDisparo(filaE, colE);
                vistaJuego.actualizarCeldaJugador(filaE, colE, resultado);
                vistaJuego.escribirEnConsola(
                        "> ENEMIGO ATACA EN [" + filaE + "," + colE + "] -> " + obtenerTextoConsola(resultado));
                disparoValido = true;
            }
        }
    }

    private void verificarFinDeJuego() {
        Juego modelo = coordinador.getModeloActual();
        if (modelo.hayAniquilacion()) {
            if (temporizador != null)
                temporizador.stop();

            if (modelo.ganoJugador1()) {
                int tiempoUsado = 180 - modelo.getTiempoRestante();
                Puntaje récord = new Puntaje(coordinador.getNombreJugadorActual(), tiempoUsado);
                GestorPuntajes.guardarPuntaje(récord);
            }

            String mensajeWin = modelo.ganoJugador1() ? "¡VICTORIA TOTAL!\nHas hundido toda la flota enemiga."
                    : "¡DERROTA CRÍTICA!\nLa computadora destruyó tu flota.";
            vistaJuego.mostrarVictoria(mensajeWin);
            System.exit(0);
        }
    }
}
