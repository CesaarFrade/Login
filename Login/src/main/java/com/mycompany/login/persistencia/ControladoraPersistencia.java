/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.login.persistencia;

import com.mycompany.login.logica.Rol;
import com.mycompany.login.logica.Usuario;
import com.mycompany.login.persistencia.exceptions.NonexistentEntityException;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author César
 */
public class ControladoraPersistencia {
    UsuarioJpaController jpaUsu = new UsuarioJpaController();
    RolJpaController jpaRol = new RolJpaController();
    
    
    public ArrayList<Usuario> traerUsuarios(){
        List<Usuario> listaUsuarios1 = jpaUsu.findUsuarioEntities();
        //SELECT * FROM usuarios
        ArrayList<Usuario> listaUsuarios2 = new ArrayList<>(listaUsuarios1);
        return listaUsuarios2;
    }  
    
    public List<Rol> traerRoles(){
        return jpaRol.findRolEntities();
    }

    public void crearUsuario(Usuario usuario) {
        jpaUsu.create(usuario);
    }

    public void eliminarUsuario(int id) throws NonexistentEntityException {
        jpaUsu.destroy(id);
    }

    public void editarUsuario(Usuario usuarioEditar) throws Exception {
        jpaUsu.edit(usuarioEditar);
    }
}
