/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
/**
 *
 * @author TATIANA
 */
package com.inventario.vista;
import com.inventario.controller.ProveedorController;
import com.inventario.model.Proveedor;
import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ProveedorForm extends JFrame {
    private ProveedorController proveedorController;
    private JTextField txtNombre;
    private JTextField txtNit;       
    private JTextField txtTelefono;   
    private JButton btnRegistrar;
    private JButton btnListar;

    public ProveedorForm() {
        proveedorController = new ProveedorController();
        setTitle("Gestión de Proveedores");
        setSize(400, 280);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(null);

        // Nombre
        JLabel lblNombre = new JLabel("Nombre:");
        lblNombre.setBounds(20, 20, 100, 25);
        add(lblNombre);
        txtNombre = new JTextField();
        txtNombre.setBounds(120, 20, 200, 25);
        add(txtNombre);

        // NIT
        JLabel lblNit = new JLabel("NIT:");
        lblNit.setBounds(20, 60, 100, 25);
        add(lblNit);
        txtNit = new JTextField();
        txtNit.setBounds(120, 60, 200, 25);
        add(txtNit);

        // Teléfono
        JLabel lblTelefono = new JLabel("Teléfono:");
        lblTelefono.setBounds(20, 100, 100, 25);
        add(lblTelefono);
        txtTelefono = new JTextField();
        txtTelefono.setBounds(120, 100, 200, 25);
        add(txtTelefono);

        // Botones
        btnRegistrar = new JButton("Registrar");
        btnRegistrar.setBounds(20, 150, 120, 30);
        add(btnRegistrar);

        btnListar = new JButton("Listar");
        btnListar.setBounds(160, 150, 120, 30);
        add(btnListar);

        // Acción registrar
        btnRegistrar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (txtNombre.getText().isEmpty() || txtNit.getText().isEmpty()
                        || txtTelefono.getText().isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Por favor complete todos los campos.");
                    return;
                }
                // ✅ Constructor con 4 parámetros correctos
                Proveedor proveedor = new Proveedor(
                    0,
                    txtNombre.getText(),
                    txtNit.getText(),
                    txtTelefono.getText()
                );
                proveedorController.registrarProveedor(proveedor);
                JOptionPane.showMessageDialog(null, "Proveedor registrado!");
            }
        });

        // ✅ Acción listar corregida
        btnListar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                proveedorController.mostrarProveedores();
            }
        });
    }

    public static void main(String[] args) {
        new ProveedorForm().setVisible(true);
    }
}