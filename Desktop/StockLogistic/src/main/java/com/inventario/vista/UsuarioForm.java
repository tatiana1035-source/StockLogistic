/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
/**
 *
 * @author TATIANA
 */
package com.inventario.vista;
import com.inventario.controller.UsuarioController;
import com.inventario.model.Usuario;
import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class UsuarioForm extends JFrame {
    private UsuarioController usuarioController;
    private JTextField txtNombre;
    private JTextField txtCorreo;
    private JPasswordField txtContraseña;
    private JTextField txtRol;       
    private JButton btnRegistrar;
    private JButton btnListar;

    public UsuarioForm() {
        usuarioController = new UsuarioController();
        setTitle("Gestión de Usuarios");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(null);

        // Nombre
        JLabel lblNombre = new JLabel("Nombre:");
        lblNombre.setBounds(20, 20, 100, 25);
        add(lblNombre);
        txtNombre = new JTextField();
        txtNombre.setBounds(120, 20, 200, 25);
        add(txtNombre);

        // Correo
        JLabel lblCorreo = new JLabel("Correo:");
        lblCorreo.setBounds(20, 60, 100, 25);
        add(lblCorreo);
        txtCorreo = new JTextField();
        txtCorreo.setBounds(120, 60, 200, 25);
        add(txtCorreo);

        // Contraseña
        JLabel lblContraseña = new JLabel("Contraseña:");
        lblContraseña.setBounds(20, 100, 100, 25);
        add(lblContraseña);
        txtContraseña = new JPasswordField();
        txtContraseña.setBounds(120, 100, 200, 25);
        add(txtContraseña);

        // Rol ✅
        JLabel lblRol = new JLabel("Rol:");
        lblRol.setBounds(20, 140, 100, 25);
        add(lblRol);
        txtRol = new JTextField();
        txtRol.setBounds(120, 140, 200, 25);
        add(txtRol);

        // Botones
        btnRegistrar = new JButton("Registrar");
        btnRegistrar.setBounds(20, 190, 120, 30);
        add(btnRegistrar);

        btnListar = new JButton("Listar");
        btnListar.setBounds(160, 190, 120, 30);
        add(btnListar);

        // Acción registrar
        btnRegistrar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (txtNombre.getText().isEmpty() || txtCorreo.getText().isEmpty()
                        || txtContraseña.getPassword().length == 0 || txtRol.getText().isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Por favor complete todos los campos.");
                    return;
                }
                // ✅ Constructor con 5 parámetros correctos
                Usuario usuario = new Usuario(
                    0,
                    txtNombre.getText(),
                    txtCorreo.getText(),
                    new String(txtContraseña.getPassword()),
                    txtRol.getText()
                );
                usuarioController.registrarUsuario(usuario);
                JOptionPane.showMessageDialog(null, "Usuario registrado!");
            }
        });

        // ✅ Acción listar corregida
        btnListar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                usuarioController.mostrarUsuarios();
            }
        });
    }

    public static void main(String[] args) {
        new UsuarioForm().setVisible(true);
    }
}