/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
/**
 *
 * @author TATIANA
 */
package com.inventario.controller;

import com.inventario.service.InventarioService;
import com.inventario.model.Inventario;
import java.util.List;

public class InventarioController {
    private InventarioService inventarioService;
    
    public InventarioController() {
        this.inventarioService = new InventarioService(); 
    }
    
    // Registrar nuevo inventario
    public void registrarInventario(Inventario inventario) {
        inventarioService.agregarInventario(inventario);
        System.out.println("Inventario registrado correctamente.");
    }
    
    // Actualizar inventario
    public void actualizarInventario(int id, Inventario nuevoInventario) {
        inventarioService.actualizarInventario(id, nuevoInventario);
        System.out.println("Inventario actualizado correctamente.");
    }
    
    // Listar inventario
    public List<Inventario> listarInventario() {
        return inventarioService.obtenerTodos(); // 
    }
     
    // Eliminar inventario
    public void eliminarInventario(int id) {
        inventarioService.eliminarInventario(id);
        System.out.println("Inventario eliminado correctamente.");
    }
}
