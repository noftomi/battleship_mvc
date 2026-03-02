package vista;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class VentanaColocacion extends JFrame {
    private JButton[][] botonesTablero;
    private JLabel lblInfoBarco;
    private JButton btnOrientacion;
    private JButton btnComenzar;

    // Paleta de colores Táctica / Pixel Art
    private Color colorFondo = new Color(139, 139, 139); // Gris base
    private Color colorAgua = new Color(63, 118, 228); // Azul agua
    private Color colorBarco = new Color(116, 85, 53); // Marrón madera para tus naves
    private Color colorBorde = new Color(59, 41, 19); // Marrón oscuro
    private Font fuentePixel = new Font("Monospaced", Font.BOLD, 18);

    public VentanaColocacion() {
        setTitle("BATALLA NAVAL - CENTRO DE MANDO");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(20, 20)); // Espaciado entre paneles
        getContentPane().setBackground(colorFondo);
        ((JPanel) getContentPane()).setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JPanel panelCentro = new JPanel(new FlowLayout(FlowLayout.CENTER));
        panelCentro.setBackground(colorFondo);

        JPanel rejilla = new JPanel(new GridLayout(10, 10));
        rejilla.setBackground(colorFondo);
        rejilla.setPreferredSize(new Dimension(450, 450)); // Tamaño fijo cuadrado

        botonesTablero = new JButton[10][10];
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                JButton boton = new JButton();
                boton.setBackground(colorAgua);
                boton.setBorder(BorderFactory.createLineBorder(colorBorde, 2));
                boton.setFocusPainted(false);
                botonesTablero[i][j] = boton;
                rejilla.add(boton);
            }
        }
        panelCentro.add(rejilla);
        add(panelCentro, BorderLayout.CENTER);

        JPanel panelControles = new JPanel(new GridLayout(4, 1, 0, 20));
        panelControles.setBackground(colorFondo);
        panelControles.setPreferredSize(new Dimension(250, 0));

        btnOrientacion = crearBotonTactico("ORIENTACIÓN:\nHORIZONTAL");
        btnComenzar = crearBotonTactico("INICIAR COMBATE");
        btnComenzar.setEnabled(false);
        btnComenzar.setBackground(Color.DARK_GRAY); // Color apagado inicial

        panelControles.add(new JLabel()); // Espacio vacío arriba
        panelControles.add(btnOrientacion);
        panelControles.add(btnComenzar);
        add(panelControles, BorderLayout.EAST);

        setLocationRelativeTo(null);
    }

    private JButton crearBotonTactico(String texto) {
        JButton boton = new JButton("<html><center>" + texto.replace("\n", "<br>") + "</center></html>");
        boton.setFont(fuentePixel);
        boton.setBackground(colorBarco);
        boton.setForeground(Color.WHITE);
        boton.setFocusPainted(false);
        boton.setBorder(BorderFactory.createLineBorder(colorBorde, 4));
        return boton;
    }

    public void pintarCasillaBarco(int fila, int columna) {
        botonesTablero[fila][columna].setBackground(colorBarco);
        botonesTablero[fila][columna].setText("■");
        botonesTablero[fila][columna].setForeground(Color.WHITE);
    }

    public void limpiarTablero() {
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                botonesTablero[i][j].setBackground(colorAgua);
                botonesTablero[i][j].setText("");
            }
        }
    }

    public void actualizarInfo(String texto) {
        lblInfoBarco.setText(texto);
    }

    public void actualizarTextoOrientacion(String texto) {
        btnOrientacion.setText("<html><center>" + texto.replace("\n", "<br>") + "</center></html>");
    }

    public void habilitarBotonComenzar(boolean habilitar) {
        btnComenzar.setEnabled(habilitar);
        if (habilitar) {
            btnComenzar.setBackground(new Color(56, 175, 56)); // Se pone verde cuando está listo
        }
    }

    public void mostrarMensaje(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "Comando", JOptionPane.INFORMATION_MESSAGE);
    }

    public void asignarEventosTablero(ActionListener listener) {
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                botonesTablero[i][j].setActionCommand(i + "," + j);
                botonesTablero[i][j].addActionListener(listener);
            }
        }
    }

    public void asignarEventoOrientacion(ActionListener listener) {
        btnOrientacion.addActionListener(listener);
    }

    public void asignarEventoComenzar(ActionListener listener) {
        btnComenzar.addActionListener(listener);
    }
}