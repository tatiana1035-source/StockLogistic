/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
/**
 *
 * @author TATIANA
 */
package com.inventario.controller;

import com.inventario.service.ProductoService;
import com.inventario.model.Producto;
import java.util.List;

public class ProductoController {
    private ProductoService productoService;

    public ProductoController() {
        this.productoService = new ProductoService();
    }

    public void registrarProducto(Producto producto) {
        productoService.agregarProducto(producto);
        System.out.println("Producto registrado correctamente.");
    }
    
    public void mostrarProductos() {
        List<Producto> lista = productoService.obtenerTodos(); // 
        lista.forEach(p -> System.out.println(p));
    }

    public void actualizarProducto(int id, Producto nuevoProducto) {
        productoService.actualizarProducto(id, nuevoProducto);
        System.out.println("Producto actualizado correctamente.");
    }

    public void eliminarProducto(int id) {
        productoService.eliminarProducto(id);
        System.out.println("Producto eliminado correctamente.");
    }
}
