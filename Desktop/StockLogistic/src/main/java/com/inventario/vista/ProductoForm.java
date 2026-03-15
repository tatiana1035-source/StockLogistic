/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author TATIANA
 */
package com.inventario.vista;
import com.inventario.controller.ProductoController;
import com.inventario.model.Producto;
import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;

public class ProductoForm extends JFrame {
    private ProductoController productoController;
    private JTextField txtNombre;
    private JTextField txtCategoria;
    private JTextField txtPrecio;
    private JTextField txtCantidad;
    private JTextField txtStockMinimo;
    private JTextField txtUsuarioResponsable;
    private JButton btnRegistrar;
    private JButton btnListar;

    public ProductoForm() {
        productoController = new ProductoController();
        setTitle("Gestión de Productos");
        setSize(400, 380);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        // Nombre
        JLabel lblNombre = new JLabel("Nombre:");
        lblNombre.setBounds(20, 20, 130, 25);
        add(lblNombre);
        txtNombre = new JTextField();
        txtNombre.setBounds(160, 20, 200, 25);
        add(txtNombre);

        // Categoría
        JLabel lblCategoria = new JLabel("Categoría:");
        lblCategoria.setBounds(20, 60, 130, 25);
        add(lblCategoria);
        txtCategoria = new JTextField();
        txtCategoria.setBounds(160, 60, 200, 25);
        add(txtCategoria);

        // Precio
        JLabel lblPrecio = new JLabel("Precio:");
        lblPrecio.setBounds(20, 100, 130, 25);
        add(lblPrecio);
        txtPrecio = new JTextField();
        txtPrecio.setBounds(160, 100, 200, 25);
        add(txtPrecio);

        // Cantidad
        JLabel lblCantidad = new JLabel("Cantidad:");
        lblCantidad.setBounds(20, 140, 130, 25);
        add(lblCantidad);
        txtCantidad = new JTextField();
        txtCantidad.setBounds(160, 140, 200, 25);
        add(txtCantidad);

        // Stock Mínimo
        JLabel lblStockMinimo = new JLabel("Stock Mínimo:");
        lblStockMinimo.setBounds(20, 180, 130, 25);
        add(lblStockMinimo);
        txtStockMinimo = new JTextField();
        txtStockMinimo.setBounds(160, 180, 200, 25);
        add(txtStockMinimo);

        // Usuario Responsable
        JLabel lblUsuario = new JLabel("Responsable:");
        lblUsuario.setBounds(20, 220, 130, 25);
        add(lblUsuario);
        txtUsuarioResponsable = new JTextField();
        txtUsuarioResponsable.setBounds(160, 220, 200, 25);
        add(txtUsuarioResponsable);

        // Botones
        btnRegistrar = new JButton("Registrar");
        btnRegistrar.setBounds(20, 270, 120, 30);
        add(btnRegistrar);

        btnListar = new JButton("Listar");
        btnListar.setBounds(160, 270, 120, 30);
        add(btnListar);

        // Acción registrar
        btnRegistrar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (txtNombre.getText().isEmpty() || txtPrecio.getText().isEmpty()
                        || txtCategoria.getText().isEmpty() || txtCantidad.getText().isEmpty()
                        || txtStockMinimo.getText().isEmpty() || txtUsuarioResponsable.getText().isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Por favor complete todos los campos.");
                    return;
                }
                try {
                    String nombre = txtNombre.getText();
                    String categoria = txtCategoria.getText();
                    double precio = Double.parseDouble(txtPrecio.getText());
                    int cantidad = Integer.parseInt(txtCantidad.getText());
                    int stockMinimo = Integer.parseInt(txtStockMinimo.getText());
                    String responsable = txtUsuarioResponsable.getText();

                    // ✅ Constructor correcto con todos los parámetros
                    Producto producto = new Producto(
                        nombre, categoria, precio, cantidad,
                        stockMinimo, LocalDate.now(), responsable
                    );
                    productoController.registrarProducto(producto);
                    JOptionPane.showMessageDialog(null, "Producto registrado!");
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(null, "Precio o cantidad inválidos.");
                }
            }
        });

        // Acción listar
        btnListar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                productoController.mostrarProductos();
            }
        });
    }

    public static void main(String[] args) {
        ProductoForm form = new ProductoForm();
        form.setVisible(true);
    }
}