/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author TATIANA
 */
package com.inventario.integracion;

public class SincronizadorCloud {
    public void subirDatos(String datos){
    System.out.println("Datos subidos a la nube:" + datos);  
}

public void descargarDatos(){
    System.out.println("Datos descargados desde la nube.");               
}

public void sincronizarInventario(String inventario){
    System.out.println("Inventario sincronizado con la nube: " + inventario);
}
}




