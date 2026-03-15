/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author TATIANA
 */
package com.inventario.test;

import com.inventario.dao.ProductoDAO;
import com.inventario.model.Producto;

public class TestProductos {
    public static void main(String[] args) {
        ProductoDAO dao = new ProductoDAO();

        // Listar productos
        for (Producto p : dao.listarProductos()) {
            System.out.println("ID: " + p.getId() +
                               " Nombre: " + p.getNombre() +
                               " Precio: " + p.getPrecio());
        }
    }
}
