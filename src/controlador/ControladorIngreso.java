package controlador;

import vista.VentanaIngreso;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ControladorIngreso {
    private ControladorPrincipal coordinador;
    private VentanaIngreso vistaIngreso;

    public ControladorIngreso(ControladorPrincipal coordinador) {
        this.coordinador = coordinador;
        this.vistaIngreso = new VentanaIngreso();
        inicializarEventos();
    }

    private void inicializarEventos() {
        vistaIngreso.asignarEventoEntrar(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String nombre = vistaIngreso.getNombre().trim();
                coordinador.ingresoTerminado(nombre);
            }
        });
    }

    public void mostrarVista() {
        vistaIngreso.setVisible(true);
    }

    public void ocultarVista() {
        vistaIngreso.setVisible(false);
    }
}
