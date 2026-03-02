package vista;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import modelo.ResultadoDisparo;

public class VentanaJuego extends JFrame {
    private JLabel lblReloj;
    private JButton[][] botonesJugador;
    private JButton[][] botonesEnemigo;
    private JTextArea consolaRetro;
    private JButton btnGuardar;

    private Color colorFondo = new Color(139, 139, 139);
    private Color colorAgua = new Color(63, 118, 228); // Azul vibrante
    private Color colorBorde = new Color(59, 41, 19); // Marrón oscuro para bordes gruesos
    private Font fuentePixel = new Font("Monospaced", Font.BOLD, 16);

    public VentanaJuego() {
        setTitle("BATALLA NAVAL - RADAR TÁCTICO");
        setSize(1000, 600);
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setLayout(new BorderLayout());
        getContentPane().setBackground(colorFondo);

        JPanel panelTableros = new JPanel(new GridLayout(1, 2, 20, 0));
        panelTableros.setBackground(colorFondo);
        panelTableros.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        botonesJugador = construirCuadricula(panelTableros, "FLOTA ALIADA");
        botonesEnemigo = construirCuadricula(panelTableros, "RADAR ENEMIGO");

        lblReloj = new JLabel("TIEMPO RESTANTE: 03:00", SwingConstants.CENTER);
        lblReloj.setFont(new Font("Monospaced", Font.BOLD, 28));
        lblReloj.setForeground(new Color(220, 50, 50)); // Rojo alarma
        lblReloj.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        add(lblReloj, BorderLayout.NORTH);

        add(panelTableros, BorderLayout.CENTER);

        // Construimos la consola y el botón de guardado
        construirPanelInferior();

        setLocationRelativeTo(null); // Centrar en pantalla
    }

    // --- MÉTODOS DE CONSTRUCCIÓN VISUAL ---

    private JButton[][] construirCuadricula(JPanel panelPadre, String titulo) {
        JPanel panelGrid = new JPanel(new BorderLayout());
        panelGrid.setBackground(colorFondo);

        JLabel lblTitulo = new JLabel(titulo, SwingConstants.CENTER);
        lblTitulo.setForeground(Color.BLACK);
        lblTitulo.setFont(new Font("Monospaced", Font.BOLD, 22));
        lblTitulo.setBorder(BorderFactory.createEmptyBorder(0, 0, 10, 0));
        panelGrid.add(lblTitulo, BorderLayout.NORTH);

        JPanel rejilla = new JPanel(new GridLayout(10, 10));
        rejilla.setBackground(colorFondo);
        JButton[][] matrizBotones = new JButton[10][10];

        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                JButton boton = new JButton();
                boton.setBackground(colorAgua);
                boton.setBorder(BorderFactory.createLineBorder(colorBorde, 2)); // Borde grueso pixel
                boton.setFocusPainted(false);
                boton.setFont(new Font("Monospaced", Font.BOLD, 24));

                matrizBotones[i][j] = boton;
                rejilla.add(boton);
            }
        }
        panelGrid.add(rejilla, BorderLayout.CENTER);
        panelPadre.add(panelGrid);

        return matrizBotones;
    }

    private void construirPanelInferior() {
        JPanel panelInferior = new JPanel(new BorderLayout());
        panelInferior.setBackground(colorFondo);

        // Consola de texto
        consolaRetro = new JTextArea(5, 50);
        consolaRetro.setBackground(Color.BLACK);
        consolaRetro.setForeground(Color.GREEN);
        consolaRetro.setFont(fuentePixel);
        consolaRetro.setEditable(false);
        consolaRetro.setText("SISTEMA INICIADO...\n");

        JScrollPane scroll = new JScrollPane(consolaRetro);
        scroll.setBorder(BorderFactory.createLineBorder(colorBorde, 4));
        panelInferior.add(scroll, BorderLayout.CENTER);

        // Panel derecho inferior para botones tácticos
        JPanel panelBotones = new JPanel();
        panelBotones.setBackground(colorFondo);
        panelBotones.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        btnGuardar = new JButton("GUARDAR PARTIDA");
        btnGuardar.setBackground(new Color(116, 85, 53)); // Marrón
        btnGuardar.setForeground(Color.WHITE);
        btnGuardar.setFont(fuentePixel);
        btnGuardar.setFocusPainted(false);
        btnGuardar.setBorder(BorderFactory.createLineBorder(colorBorde, 4));

        panelBotones.add(btnGuardar);
        panelInferior.add(panelBotones, BorderLayout.EAST);

        add(panelInferior, BorderLayout.SOUTH);
    }

    // --- MÉTODOS PARA ACTUALIZAR LA VISTA (El Controlador los llama) ---

    public void actualizarCeldaEnemiga(int fila, int columna, ResultadoDisparo resultado) {
        JButton boton = botonesEnemigo[fila][columna];
        if (resultado == ResultadoDisparo.IMPACTO || resultado == ResultadoDisparo.HUNDIDO) {
            boton.setBackground(new Color(255, 90, 0)); // Naranja "Lava/Fuego"
            boton.setForeground(Color.BLACK);
            boton.setText("X");
        } else if (resultado == ResultadoDisparo.AGUA) {
            boton.setBackground(new Color(100, 100, 100)); // Gris oscuro
            boton.setForeground(Color.WHITE);
            boton.setText("~");
        }
    }

    public void limpiarCeldaEnemiga(int fila, int columna) {
        JButton boton = botonesEnemigo[fila][columna];
        boton.setBackground(colorAgua);
        boton.setText("");
    }

    public void escribirEnConsola(String mensaje) {
        consolaRetro.append(mensaje + "\n");
        // Scroll automático hacia abajo
        consolaRetro.setCaretPosition(consolaRetro.getDocument().getLength());
    }

    public void actualizarCeldaJugador(int fila, int columna, ResultadoDisparo resultado) {
        JButton boton = botonesJugador[fila][columna];
        if (resultado == ResultadoDisparo.IMPACTO || resultado == ResultadoDisparo.HUNDIDO) {
            boton.setBackground(new Color(255, 90, 0)); // Naranja Lava/Fuego
            boton.setForeground(Color.BLACK);
            boton.setText("X");
        } else if (resultado == ResultadoDisparo.AGUA) {
            boton.setBackground(new Color(100, 100, 100)); // Gris oscuro
            boton.setForeground(Color.WHITE);
            boton.setText("~");
        }
    }

    public void limpiarTableros() {
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                limpiarCeldaEnemiga(i, j);
                limpiarCeldaAliada(i, j);
            }
        }
    }

    public void pintarCasillaBarcoAliado(int fila, int columna) {
        JButton boton = botonesJugador[fila][columna];
        // Mismo color que en VentanaColocacion
        boton.setBackground(new Color(116, 85, 53)); // Marrón madera
        boton.setText("■");
        boton.setForeground(Color.WHITE);
    }

    public void limpiarCeldaAliada(int fila, int columna) {
        JButton boton = botonesJugador[fila][columna];
        boton.setBackground(colorAgua);
        boton.setText("");
        boton.setForeground(Color.BLACK);
    }

    public void limpiarConsola() {
        consolaRetro.setText("SISTEMA INICIADO...\n");
    }

    public void asignarEventosEnemigo(ActionListener listener) {
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                botonesEnemigo[i][j].setActionCommand(i + "," + j);
                botonesEnemigo[i][j].addActionListener(listener);
            }
        }
    }

    public void asignarEventoGuardar(ActionListener listener) {
        btnGuardar.addActionListener(listener);
    }

    public void actualizarReloj(String tiempoFormateado) {
        lblReloj.setText("TIEMPO RESTANTE: " + tiempoFormateado);
    }

    public void mostrarVictoria(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "FIN DEL COMBATE", JOptionPane.WARNING_MESSAGE);
    }

    public boolean pedirConfirmacionSalida() {
        int confirmacion = JOptionPane.showConfirmDialog(this,
                "¿Salir al escritorio y perder el progreso no guardado?",
                "Confirmar salida",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE);
        return confirmacion == JOptionPane.YES_OPTION;
    }
}