
/**
 *
 * @author kevin
 */

package com.mycompany.fidness;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class VentanaRegistro extends JFrame {

    private JTextField tfNombre;
    private JPasswordField pfPass;
    private JTextField tfCorreo;
    private JComboBox<String> cbRol;
    private JButton btnGuardar, btnCancelar;

    public VentanaRegistro() {
        setTitle("Registro - Fidness");
        setSize(380, 280);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        initComponents();
    }

    private void initComponents() {
        JLabel title = new JLabel("Registro de usuario", SwingConstants.CENTER);
        title.setFont(new Font("SansSerif", Font.BOLD, 16));

        tfNombre = new JTextField();
        pfPass = new JPasswordField();
        tfCorreo = new JTextField();
        cbRol = new JComboBox<>(new String[] {"usuario","entrenador","admin"});

        btnGuardar = new JButton("Guardar");
        btnCancelar = new JButton("Cancelar");

        JPanel form = new JPanel(new GridLayout(8,1,5,5));
        form.add(new JLabel("Nombre de usuario:"));
        form.add(tfNombre);
        form.add(new JLabel("Contraseña:"));
        form.add(pfPass);
        form.add(new JLabel("Correo:"));
        form.add(tfCorreo);
        form.add(new JLabel("Rol:"));
        form.add(cbRol);

        JPanel botones = new JPanel();
        botones.add(btnGuardar);
        botones.add(btnCancelar);

        getContentPane().setLayout(new BorderLayout(8,8));
        getContentPane().add(title, BorderLayout.NORTH);
        getContentPane().add(form, BorderLayout.CENTER);
        getContentPane().add(botones, BorderLayout.SOUTH);

        btnGuardar.addActionListener(e -> guardar());
        btnCancelar.addActionListener(e -> dispose());
    }

    private void guardar() {
        String nombre = tfNombre.getText().trim();
        String pass = new String(pfPass.getPassword()).trim();
        String correo = tfCorreo.getText().trim();
        String rol = (String) cbRol.getSelectedItem();

        if (nombre.isEmpty() || pass.isEmpty() || correo.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Complete todos los campos.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        Usuario u;
        if ("entrenador".equalsIgnoreCase(rol)) {
            u = new Entrenador(nombre, pass, correo, "General");
        } else if ("admin".equalsIgnoreCase(rol)) {
            u = new Administrador(nombre, pass, correo);
        } else {
            u = new Usuario(nombre, pass, correo, "usuario");
        }

        boolean ok = UsuarioDAO.agregarUsuario(u);
        if (ok) {
            JOptionPane.showMessageDialog(this, "Usuario registrado con éxito.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
            tfNombre.setText(""); pfPass.setText(""); tfCorreo.setText("");
        } else {
            JOptionPane.showMessageDialog(this, "Nombre de usuario ya existe.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}

