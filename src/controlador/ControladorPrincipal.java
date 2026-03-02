package controlador;

import modelo.Juego;

public class ControladorPrincipal {
    private Juego modeloActual;
    private String nombreJugadorActual = "Anónimo";

    private ControladorIngreso controladorIngreso;
    private ControladorMenu controladorMenu;
    private ControladorColocacion controladorColocacion;
    private ControladorJuego controladorJuego;

    public ControladorPrincipal() {
        this.modeloActual = new Juego(nombreJugadorActual);

        this.controladorIngreso = new ControladorIngreso(this);
        this.controladorMenu = new ControladorMenu(this);
        this.controladorColocacion = new ControladorColocacion(this);
        this.controladorJuego = new ControladorJuego(this);
    }

    public void iniciar() {
        controladorIngreso.mostrarVista();
    }

    public void ingresoTerminado(String nombre) {
        if (!nombre.trim().isEmpty()) {
            this.nombreJugadorActual = nombre;
        }
        controladorIngreso.ocultarVista();
        controladorMenu.mostrarVista();
    }

    public void iniciarNuevaPartida() {
        this.modeloActual = new Juego(nombreJugadorActual);
        controladorMenu.ocultarVista();
        controladorColocacion.iniciarFaseColocacion();
    }

    public void irAScoreboard() {
        controladorMenu.ocultarVista();
        controladorMenu.mostrarScoreboard();
    }

    public void volverDeScoreboard() {
        controladorMenu.ocultarScoreboard();
        controladorMenu.mostrarVista();
    }

    public void terminarColocacion() {
        controladorColocacion.ocultarVista();
        controladorJuego.iniciarCombate();
    }

    // Navegación de Carga
    public void cargarPartidaExitosa(Juego juegoCargado) {
        this.modeloActual = juegoCargado;
        controladorMenu.ocultarVista();
        controladorJuego.iniciarPartidaCargada();
    }

    public Juego getModeloActual() {
        return modeloActual;
    }

    public String getNombreJugadorActual() {
        return nombreJugadorActual;
    }

    public void setModeloActual(Juego modeloActual) {
        this.modeloActual = modeloActual;
    }
}
