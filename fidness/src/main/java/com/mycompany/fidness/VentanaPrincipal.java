
/**
 *
 * @author kevin
 */

package com.mycompany.fidness;

import javax.swing.*;
import java.awt.*;

public class VentanaPrincipal extends JFrame {

    private Usuario usuario;
    private JLabel lblBienvenida;
    private JButton btnCerrar, btnVerRutina;
    private JLabel lblContador;
    private Thread hiloContador;
    private boolean running = true;

    public VentanaPrincipal(Usuario usuario) {
        this.usuario = usuario;
        setTitle("Fidness - Principal");
        setSize(460, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        initComponents();
        iniciarContadorSesion(); // ejemplo multihilo opcional
    }

    private void initComponents() {
        lblBienvenida = new JLabel("¡Bienvenido " + usuario.getNombreUsuario() + "!", SwingConstants.CENTER);
        lblBienvenida.setFont(new Font("SansSerif", Font.BOLD, 16));

        lblContador = new JLabel("Tiempo en sesión: 0s", SwingConstants.CENTER);

        btnVerRutina = new JButton("Ver Rutina (ejemplo)");
        btnCerrar = new JButton("Cerrar sesión");

        btnVerRutina.addActionListener(e -> mostrarRutinaEjemplo());
        btnCerrar.addActionListener(e -> {
            running = false;
            if (hiloContador != null) hiloContador.interrupt();
            VentanaLogin vl = new VentanaLogin();
            vl.setVisible(true);
            this.dispose();
        });

        JPanel p = new JPanel();
        p.add(btnVerRutina);
        p.add(btnCerrar);

        getContentPane().setLayout(new BorderLayout(8,8));
        getContentPane().add(lblBienvenida, BorderLayout.NORTH);
        getContentPane().add(lblContador, BorderLayout.CENTER);
        getContentPane().add(p, BorderLayout.SOUTH);
    }

    private void mostrarRutinaEjemplo() {
        // Crear rutina de ejemplo y mostrar en JOptionPane
        Rutina r = new Rutina("R1", "Full Body Inicio", "Principiante");
        r.agregarEjercicio(new Ejercicio("Flexiones", "Pecho", 3, 10, 0));
        r.agregarEjercicio(new Ejercicio("Sentadillas", "Pierna", 3, 12, 0));
        r.agregarEjercicio(new Ejercicio("Plancha", "Core", 2, 60, 0));
        StringBuilder sb = new StringBuilder();
        sb.append("Rutina: ").append(r.getNombre()).append("\n");
        for (Ejercicio e : r.getEjercicios()) {
            sb.append("- ").append(e).append("\n");
        }
        JOptionPane.showMessageDialog(this, sb.toString(), "Rutina asignada", JOptionPane.INFORMATION_MESSAGE);
    }

    // Ejemplo multihilo: contador de segundos en sesión
    private void iniciarContadorSesion() {
        hiloContador = new Thread(() -> {
            int segundos = 0;
            while (running) {
                final int s = segundos;
                SwingUtilities.invokeLater(() -> lblContador.setText("Tiempo en sesión: " + s + "s"));
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException ex) {
                    break;
                }
                segundos++;
            }
        });
        hiloContador.start();
    }
}
