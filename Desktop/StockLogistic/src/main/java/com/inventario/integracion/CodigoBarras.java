/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author TATIANA
 */
package com.inventario.integracion;

public class CodigoBarras {
    public String generarCodigo(String producto){
        return "COD-" + producto.hashCode();
    }
    
    public String leerCodigo(String codigo){
        return "Producto identificado con codigo:" + codigo;
    }    
}
