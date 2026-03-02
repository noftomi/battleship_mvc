package vista;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class VentanaIngreso extends JFrame {
    private JTextField txtNombre;
    private JButton btnEntrar;

    private Color colorFondo = new Color(139, 139, 139);
    private Color colorBoton = new Color(116, 85, 53);
    private Color colorBorde = new Color(59, 41, 19);

    public VentanaIngreso() {
        setTitle("IDENTIFICACIÓN DE COMANDANTE");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        getContentPane().setBackground(colorFondo);

        JLabel lblTitulo = new JLabel("INGRESE SU NOMBRE", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Monospaced", Font.BOLD, 24));
        lblTitulo.setForeground(Color.WHITE);
        lblTitulo.setBorder(BorderFactory.createEmptyBorder(30, 0, 20, 0));
        add(lblTitulo, BorderLayout.NORTH);

        JPanel panelCentro = new JPanel(new FlowLayout());
        panelCentro.setBackground(colorFondo);

        txtNombre = new JTextField(15);
        txtNombre.setFont(new Font("Monospaced", Font.BOLD, 20));
        txtNombre.setHorizontalAlignment(JTextField.CENTER);
        txtNombre.setBackground(Color.BLACK);
        txtNombre.setForeground(Color.GREEN);
        txtNombre.setBorder(BorderFactory.createLineBorder(colorBorde, 4));
        panelCentro.add(txtNombre);
        add(panelCentro, BorderLayout.CENTER);

        JPanel panelSur = new JPanel();
        panelSur.setBackground(colorFondo);
        panelSur.setBorder(BorderFactory.createEmptyBorder(0, 0, 30, 0));

        btnEntrar = new JButton("ACCEDER AL SISTEMA");
        btnEntrar.setFont(new Font("Monospaced", Font.BOLD, 18));
        btnEntrar.setBackground(colorBoton);
        btnEntrar.setForeground(Color.WHITE);
        btnEntrar.setFocusPainted(false);
        btnEntrar.setBorder(BorderFactory.createLineBorder(colorBorde, 4));
        panelSur.add(btnEntrar);

        add(panelSur, BorderLayout.SOUTH);
        setLocationRelativeTo(null);
    }

    public String getNombre() { return txtNombre.getText(); }
    public void asignarEventoEntrar(ActionListener listener) { btnEntrar.addActionListener(listener); }
}