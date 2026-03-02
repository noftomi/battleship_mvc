package controlador;

import modelo.GestorPuntajes;
import modelo.Puntaje;
import vista.VentanaMenu;
import vista.VentanaScoreboard;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

public class ControladorMenu {
    private ControladorPrincipal coordinador;
    private VentanaMenu menu;
    private VentanaScoreboard vistaScoreboard;
    private GestorPartidas gestorPartidas;

    public ControladorMenu(ControladorPrincipal coordinador) {
        this.coordinador = coordinador;
        this.menu = new VentanaMenu();
        this.vistaScoreboard = new VentanaScoreboard();
        this.gestorPartidas = new GestorPartidas();
        inicializarEventos();
    }

    private void inicializarEventos() {
        menu.asignarEventoNuevaPartida(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                coordinador.iniciarNuevaPartida();
            }
        });

        menu.asignarEventoPuntajes(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                cargarTablaPosiciones();
                coordinador.irAScoreboard();
            }
        });

        menu.asignarEventoCargar(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (!gestorPartidas.cargarPartida(coordinador)) {
                    menu.mostrarError("No se encontró partida guardada o archivo corrupto.");
                }
            }
        });

        menu.asignarEventoSalir(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
            }
        });

        vistaScoreboard.asignarEventoVolver(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                coordinador.volverDeScoreboard();
            }
        });
    }

    private void cargarTablaPosiciones() {
        List<Puntaje> lista = GestorPuntajes.cargarPuntajes();
        StringBuilder sb = new StringBuilder("\n");

        if (lista.isEmpty()) {
            sb.append("   Aún no hay registros de victorias.");
        } else {
            int top = Math.min(lista.size(), 10);
            for (int i = 0; i < top; i++) {
                Puntaje p = lista.get(i);
                sb.append("   ").append(i + 1).append(". ").append(p.getNombre())
                        .append(" - ").append(p.getTiempoUtilizado()).append(" seg\n\n");
            }
        }
        vistaScoreboard.actualizarLista(sb.toString());
    }

    public void mostrarVista() {
        menu.setVisible(true);
    }

    public void ocultarVista() {
        menu.setVisible(false);
    }

    public void mostrarScoreboard() {
        vistaScoreboard.setVisible(true);
    }

    public void ocultarScoreboard() {
        vistaScoreboard.setVisible(false);
    }
}
