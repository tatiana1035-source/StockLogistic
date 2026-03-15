/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author TATIANA
 */ 
package com.inventario.vista;

import javax.swing.*;

public class MainForm extends JFrame {
    private JButton btnProductos;
    private JButton btnUsuarios;
    private JButton btnProveedores;
    private JButton btnSalir;

    public MainForm() {
        setTitle("Menú Principal Inventario");
        setSize(400, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        btnProductos = new JButton("Gestión de Productos");
        btnProductos.setBounds(100, 30, 200, 25);
        add(btnProductos);

        btnUsuarios = new JButton("Gestión de Usuarios");
        btnUsuarios.setBounds(100, 70, 200, 25);
        add(btnUsuarios);

        btnProveedores = new JButton("Gestión de Proveedores");
        btnProveedores.setBounds(100, 110, 200, 25);
        add(btnProveedores);

        btnSalir = new JButton("Salir");
        btnSalir.setBounds(100, 150, 200, 25);
        add(btnSalir);

        // Acciones con lambdas
        btnProductos.addActionListener(e -> new ProductoForm().setVisible(true));
        btnUsuarios.addActionListener(e -> new UsuarioForm().setVisible(true));
        btnProveedores.addActionListener(e -> new ProveedorForm().setVisible(true));
        btnSalir.addActionListener(e -> System.exit(0));
    }

    public static void main(String[] args) {
        new MainForm().setVisible(true);
    }
}

