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
import javax.swing.*;


public class LoginForm extends JFrame {
    private UsuarioController usuarioController;

    private JTextField txtCorreo;
    private JPasswordField txtContraseña;
    private JButton btnLogin;

    public LoginForm() {
        usuarioController = new UsuarioController();

        setTitle("Login Inventario");
        setSize(300, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        JLabel lblCorreo = new JLabel("Correo:");
        lblCorreo.setBounds(20, 20, 100, 25);
        add(lblCorreo);

        txtCorreo = new JTextField();
        txtCorreo.setBounds(120, 20, 150, 25);
        add(txtCorreo);

        JLabel lblContraseña = new JLabel("Contraseña:");
        lblContraseña.setBounds(20, 60, 100, 25);
        add(lblContraseña);

        txtContraseña = new JPasswordField();
        txtContraseña.setBounds(120, 60, 150, 25);
        add(txtContraseña);

        btnLogin = new JButton("Ingresar");
        btnLogin.setBounds(90, 100, 120, 25);
        add(btnLogin);

        btnLogin.addActionListener(e -> {
            String correo = txtCorreo.getText();
            String contraseña = new String(txtContraseña.getPassword());

            if (usuarioController.validarLogin(correo, contraseña)) {
                JOptionPane.showMessageDialog(null, "Login exitoso!");
                dispose();
                new MainForm().setVisible(true);
            } else {
                JOptionPane.showMessageDialog(null, "Credenciales inválidas. Intente de nuevo.");
            }
        });
    }

    public static void main(String[] args) {
        new LoginForm().setVisible(true);
    }
}


