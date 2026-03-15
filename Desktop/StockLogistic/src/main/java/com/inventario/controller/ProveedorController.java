/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
/**
 *
 * @author TATIANA
 */
package com.inventario.controller;

import com.inventario.service.ProveedorService;
import com.inventario.model.Proveedor;
import java.util.List;

public class ProveedorController {
    private ProveedorService proveedorService;

    public ProveedorController() {
        this.proveedorService = new ProveedorService();
    }

    // Registrar nuevo proveedor
    public void registrarProveedor(Proveedor proveedor) {
        proveedorService.agregarProveedor(proveedor);
        System.out.println("Proveedor registrado correctamente.");
    }

    // Mostrar todos los proveedores
    public void mostrarProveedores() {
        List<Proveedor> lista = proveedorService.obtenerTodos(); // 
        lista.forEach(p -> System.out.println(p));
    }

    // Actualizar proveedor
    public void actualizarProveedor(int id, Proveedor nuevoProveedor) {
        proveedorService.actualizarProveedor(id, nuevoProveedor);
        System.out.println("Proveedor actualizado correctamente.");
    }

    // Eliminar proveedor
    public void eliminarProveedor(int id) {
        proveedorService.eliminarProveedor(id);
        System.out.println("Proveedor eliminado correctamente.");
    }
}
