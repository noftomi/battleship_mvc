package vista;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class VentanaMenu extends JFrame {
    private JButton btnNuevaPartida;
    private JButton btnCargarPartida;
    private JButton btnVerPuntajes;
    private JButton btnSalir;

    private Color colorFondo = new Color(139, 139, 139);
    private Color colorBoton = new Color(116, 85, 53);
    private Color colorBordeBoton = new Color(59, 41, 19);
    private Color colorTexto = Color.WHITE;
    private Font fuentePixel = new Font("Monospaced", Font.BOLD, 22);

    public VentanaMenu() {
        setTitle("BATALLA NAVAL");
        setSize(500, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        getContentPane().setBackground(colorFondo);

        JPanel panelBotones = new JPanel();
        panelBotones.setLayout(new GridLayout(4, 1, 0, 25));
        panelBotones.setBackground(colorFondo);
        panelBotones.setBorder(BorderFactory.createEmptyBorder(20, 70, 70, 70));

        btnNuevaPartida = crearBotonPixel("NUEVA PARTIDA");
        btnCargarPartida = crearBotonPixel("CARGAR ESTADO");
        btnVerPuntajes = crearBotonPixel("MEJORES TIEMPOS");
        btnSalir = crearBotonPixel("SALIR DEL JUEGO");

        panelBotones.add(btnNuevaPartida);
        panelBotones.add(btnCargarPartida);
        panelBotones.add(btnVerPuntajes);
        panelBotones.add(btnSalir);

        add(panelBotones, BorderLayout.CENTER);
        setLocationRelativeTo(null);
    }

    private JButton crearBotonPixel(String texto) {
        JButton boton = new JButton(texto);
        boton.setFont(fuentePixel);
        boton.setBackground(colorBoton);
        boton.setForeground(colorTexto);
        boton.setFocusPainted(false);
        boton.setBorder(BorderFactory.createLineBorder(colorBordeBoton, 6));
        return boton;
    }

    public void asignarEventoNuevaPartida(ActionListener listener) {
        btnNuevaPartida.addActionListener(listener);
    }

    public void asignarEventoCargar(ActionListener listener) {
        btnCargarPartida.addActionListener(listener);
    }

    public void asignarEventoPuntajes(ActionListener listener) {
        btnVerPuntajes.addActionListener(listener);
    }

    public void asignarEventoSalir(ActionListener listener) {
        btnSalir.addActionListener(listener);
    }

    public void mostrarError(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "Error", JOptionPane.ERROR_MESSAGE);
    }
}