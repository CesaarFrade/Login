/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.login.logica;

import com.mycompany.login.persistencia.ControladoraPersistencia;
import com.mycompany.login.persistencia.exceptions.NonexistentEntityException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JDialog;
import javax.swing.JOptionPane;

/**
 *
 * @author César
 */
public class Controladora {
    ControladoraPersistencia persistencia;

    public Controladora() {
        persistencia = new ControladoraPersistencia();
    }

    public Usuario validarUsuario(String nombreUsuario, String contrasena) {
        Usuario usu = null;
        ArrayList<Usuario> listaUsuarios = persistencia.traerUsuarios();
        for(Usuario usuario : listaUsuarios){
            if(nombreUsuario.equals(usuario.getNombreUsuario())){
                if(contrasena.equals(usuario.getContrasena())){
                    usu = usuario;
                    break;
                } else{
                    break;
                }
            }
        }
        return usu;
    }

    public ArrayList<Usuario> traerUsuarios() {
        return persistencia.traerUsuarios();
    }

    public List<Rol> traerRoles() {
        return persistencia.traerRoles();
    }

    public Rol traerRol(String nombreRol) {
        List<Rol> roles = traerRoles();
        Rol rol = null;
        for(Rol rol1 : roles){
            if(nombreRol.equals(rol1.getNombreRol())){
                rol = rol1;
                break;
            }
        }
        return rol;
    }

    public void crearUsuario(String nombreRol, String nombreUsuario, String contrasena) {
        Rol rol = traerRol(nombreRol);
        Usuario usuario = new Usuario();
        usuario.setNombreUsuario(nombreUsuario);
        usuario.setContrasena(contrasena);
        usuario.setRol(rol);
        int id = buscarId();
        usuario.setId(id + 1);
        persistencia.crearUsuario(usuario);
    }

    private int buscarId() {
        ArrayList<Usuario> usuarios = traerUsuarios();
        int idMaximo = 0;
        if(usuarios != null){
            for(Usuario usu : usuarios){
                if(usu.getId() > idMaximo){
                    idMaximo = usu.getId();
                }
            }
        }
        return idMaximo;
    }

    public void eliminarUsuario(Usuario usu) throws NonexistentEntityException {
            int id = usu.getId();
            persistencia.eliminarUsuario(id);
    }

    public void mostrarMensaje(String mensaje, String tipo, String titulo) {
        JOptionPane optionPane = new JOptionPane(mensaje);

        if (tipo.equals("Info")) {
            optionPane.setMessageType(JOptionPane.INFORMATION_MESSAGE);
        } 
        else if (tipo.equals("Error")) {
            optionPane.setMessageType(JOptionPane.ERROR_MESSAGE);
        }

        JDialog dialog = optionPane.createDialog(titulo);
        dialog.setAlwaysOnTop(true);
        dialog.setVisible(true);
    }

    public void editarUsuario(int id, String rol1, String nombreUsuario1, String contrasena1) throws Exception {
        Rol rol = traerRol(rol1);
        Usuario usuarioEditar = new Usuario(id,nombreUsuario1, contrasena1, rol);
        persistencia.editarUsuario(usuarioEditar);
    }
}
