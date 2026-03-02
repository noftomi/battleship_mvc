package vista;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class VentanaScoreboard extends JFrame {
    private JTextArea areaPuntajes;
    private JButton btnVolver;

    private Color colorFondo = new Color(139, 139, 139);
    private Color colorBorde = new Color(59, 41, 19);

    public VentanaScoreboard() {
        setTitle("MEJORES TIEMPOS");
        setSize(500, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(20, 20));
        getContentPane().setBackground(colorFondo);
        ((JPanel)getContentPane()).setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel lblTitulo = new JLabel("TOP COMANDANTES", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Monospaced", Font.BOLD, 36));
        lblTitulo.setForeground(new Color(255, 215, 0)); // Dorado
        add(lblTitulo, BorderLayout.NORTH);

        areaPuntajes = new JTextArea();
        areaPuntajes.setFont(new Font("Monospaced", Font.BOLD, 20));
        areaPuntajes.setBackground(Color.BLACK);
        areaPuntajes.setForeground(Color.WHITE);
        areaPuntajes.setEditable(false);

        JScrollPane scroll = new JScrollPane(areaPuntajes);
        scroll.setBorder(BorderFactory.createLineBorder(colorBorde, 4));
        add(scroll, BorderLayout.CENTER);

        btnVolver = new JButton("VOLVER AL MENÚ");
        btnVolver.setFont(new Font("Monospaced", Font.BOLD, 20));
        btnVolver.setBackground(new Color(116, 85, 53));
        btnVolver.setForeground(Color.WHITE);
        btnVolver.setFocusPainted(false);
        btnVolver.setBorder(BorderFactory.createLineBorder(colorBorde, 4));
        add(btnVolver, BorderLayout.SOUTH);

        setLocationRelativeTo(null);
    }

    public void actualizarLista(String texto) { areaPuntajes.setText(texto); }
    public void asignarEventoVolver(ActionListener listener) { btnVolver.addActionListener(listener); }
}