
/**
 *
 * @author kevin
 */

package com.mycompany.fidness;

import javax.swing.*;
import java.awt.*;

public class VentanaLogin extends JFrame {

    private JTextField tfUsuario;
    private JPasswordField pfPass;
    private JButton btnIniciar, btnRegistrar;

    public VentanaLogin() {
        setTitle("Login - Fidness");
        setSize(380, 230);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        initComponents();
    }

    private void initComponents() {
        JLabel title = new JLabel("Iniciar sesión", SwingConstants.CENTER);
        title.setFont(new Font("SansSerif", Font.BOLD, 16));

        tfUsuario = new JTextField();
        pfPass = new JPasswordField();

        btnIniciar = new JButton("Iniciar sesión");
        btnRegistrar = new JButton("Registrarse");

        JPanel form = new JPanel(new GridLayout(4,1,5,5));
        form.add(new JLabel("Nombre de usuario:"));
        form.add(tfUsuario);
        form.add(new JLabel("Contraseña:"));
        form.add(pfPass);

        JPanel botones = new JPanel();
        botones.add(btnIniciar);
        botones.add(btnRegistrar);

        getContentPane().setLayout(new BorderLayout(8,8));
        getContentPane().add(title, BorderLayout.NORTH);
        getContentPane().add(form, BorderLayout.CENTER);
        getContentPane().add(botones, BorderLayout.SOUTH);

        btnRegistrar.addActionListener(e -> {
            VentanaRegistro vr = new VentanaRegistro();
            vr.setVisible(true);
        });

        btnIniciar.addActionListener(e -> iniciarSesion());
    }

    private void iniciarSesion() {
        String nombre = tfUsuario.getText().trim();
        String pass = new String(pfPass.getPassword()).trim();

        if (nombre.isEmpty() || pass.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Ingrese usuario y contraseña.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        Usuario encontrado = UsuarioDAO.buscarUsuario(nombre, pass);
        if (encontrado == null) {
            JOptionPane.showMessageDialog(this, "Usuario no tiene acceso a la aplicación.", "Acceso denegado", JOptionPane.WARNING_MESSAGE);
            return;
        }

        // Abrir ventana principal con el usuario
        SwingUtilities.invokeLater(() -> {
            VentanaPrincipal vp = new VentanaPrincipal(encontrado);
            vp.setVisible(true);
        });
        this.dispose();
    }
}
