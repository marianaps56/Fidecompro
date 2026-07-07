/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.fidecompro;

/**
 *
 * Esta clase hace referecia a quien inicia sesión en la aplicación.
 */
public class Usuario extends Persona {
    private String usuario;
    private String contrasena;

    public Usuario(String nombre, int cedula, int telefono, String correo,
                   String usuario, String contrasena) {

    super(nombre, cedula, telefono, correo);
        this.usuario = usuario;
        this.contrasena = contrasena;
    }

    public boolean login(String user, String pass) {

        return usuario.equals(user) && contrasena.equals(pass);
    }

    public String getUsuario() {
        return usuario;
    }

    public String getContrasena() {
        return contrasena;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public void setContrasena(String contrasena) {
        this.contrasena = contrasena;
    }
}
   
