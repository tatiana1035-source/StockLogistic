/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author TATIANA
 */

package com.mycompany.stocklogistic;

import com.inventario.dao.ProductoDAO;
import com.inventario.model.Producto;
import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        ProductoDAO dao = new ProductoDAO();

        // Probar listar productos
        System.out.println("Lista de productos:");
        dao.listarProductos().forEach(p -> 
            System.out.println(p.getId() + " - " + p.getNombre())
        );

        // Probar agregar producto
        Producto nuevo = new Producto(
                0, // id (si tu tabla lo genera automáticamente)
                "Laptop Lenovo",
                "Tecnología",
                2500.00,
                10,
                2,
                LocalDate.now(),
                "Yuli"
        );
        dao.agregarProducto(nuevo);
        System.out.println("Producto agregado.");
    }
}
