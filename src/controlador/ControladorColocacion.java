package controlador;

import modelo.Barco;
import vista.VentanaColocacion;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ControladorColocacion {
    private ControladorPrincipal coordinador;
    private VentanaColocacion vistaColocacion;

    private int[] tamanosBarcos = { 4, 3, 3, 2 };
    private int indiceBarcoActual = 0;
    private boolean esHorizontal = true;

    public ControladorColocacion(ControladorPrincipal coordinador) {
        this.coordinador = coordinador;
        this.vistaColocacion = new VentanaColocacion();
        inicializarEventos();
    }

    private void inicializarEventos() {
        vistaColocacion.asignarEventoOrientacion(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                esHorizontal = !esHorizontal;
                String texto = esHorizontal ? "ORIENTACIÓN:\nHORIZONTAL" : "ORIENTACIÓN:\nVERTICAL";
                vistaColocacion.actualizarTextoOrientacion(texto);
            }
        });

        vistaColocacion.asignarEventosTablero(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (indiceBarcoActual >= tamanosBarcos.length)
                    return;
                String[] coordenadas = e.getActionCommand().split(",");
                int fila = Integer.parseInt(coordenadas[0]);
                int columna = Integer.parseInt(coordenadas[1]);
                intentarColocarBarco(fila, columna);
            }
        });

        vistaColocacion.asignarEventoComenzar(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                coordinador.terminarColocacion();
            }
        });
    }

    private void intentarColocarBarco(int fila, int columna) {
        int tamano = tamanosBarcos[indiceBarcoActual];
        Barco nuevoBarco = new Barco(tamano);

        boolean exito = coordinador.getModeloActual().getJugador1().getTablero().colocarBarco(nuevoBarco, fila, columna,
                esHorizontal);

        if (exito) {
            for (int i = 0; i < tamano; i++) {
                if (esHorizontal) {
                    vistaColocacion.pintarCasillaBarco(fila, columna + i);
                } else {
                    vistaColocacion.pintarCasillaBarco(fila + i, columna);
                }
            }
            indiceBarcoActual++;
            if (indiceBarcoActual < tamanosBarcos.length) {
                vistaColocacion.actualizarInfo("DESPLEGANDO: NAVE " + (indiceBarcoActual + 1) + " (Tamaño "
                        + tamanosBarcos[indiceBarcoActual] + ")");
            } else {
                vistaColocacion.actualizarInfo("¡FLOTA DESPLEGADA CON ÉXITO!");
                vistaColocacion.habilitarBotonComenzar(true);
            }
        } else {
            vistaColocacion.mostrarMensaje("Posición inválida: Choca con otra nave o sale del radar.");
        }
    }

    public void iniciarFaseColocacion() {
        indiceBarcoActual = 0;
        esHorizontal = true;

        vistaColocacion.limpiarTablero();

        vistaColocacion.actualizarInfo(
                "DESPLEGANDO: NAVE " + (indiceBarcoActual + 1) + " (Tamaño " + tamanosBarcos[indiceBarcoActual] + ")");
        vistaColocacion.habilitarBotonComenzar(false);
        vistaColocacion.setVisible(true);
    }

    public void ocultarVista() {
        vistaColocacion.setVisible(false);
    }
}
