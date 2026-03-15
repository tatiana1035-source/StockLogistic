/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
/**
 *
 * @author TATIANA
 */
package com.inventario.controller;
import com.inventario.service.UsuarioService; 
import com.inventario.model.Usuario;
import java.util.List;

public class UsuarioController {
    private UsuarioService usuarioService;

    public UsuarioController() {
        this.usuarioService = new UsuarioService();
    }

    // Registrar nuevo usuario
    public void registrarUsuario(Usuario usuario) {
        usuarioService.agregarUsuario(usuario);
        System.out.println("Usuario registrado correctamente.");
    }

    // Mostrar todos los usuarios
    public void mostrarUsuarios() {
        List<Usuario> lista = usuarioService.obtenerTodos();
        lista.forEach(u -> System.out.println(u));
    }

    // Consultar usuario por ID
    public Usuario consultarUsuario(int id) {
        return usuarioService.obtenerPorId(id);
    }

    // Actualizar usuario
    public void actualizarUsuario(int id, Usuario nuevoUsuario) {
        usuarioService.actualizarUsuario(id, nuevoUsuario);
        System.out.println("Usuario actualizado correctamente.");
    }

    // Eliminar usuario
    public void eliminarUsuario(int id) {
        usuarioService.eliminarUsuario(id);
        System.out.println("Usuario eliminado correctamente.");
    }

    // ✅ Método validarLogin agregado
    public boolean validarLogin(String correo, String clave) {
        List<Usuario> lista = usuarioService.obtenerTodos();
        for (Usuario u : lista) {
            if (u.getCorreo().equals(correo) && u.getClave().equals(clave)) {
                return true;
            }
        }
        return false;
    }
}