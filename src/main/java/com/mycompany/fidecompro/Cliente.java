/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.fidecompro;

/**
 *
 * @author mariana
 */
public class Cliente extends Persona {
    private String tipoCliente; //Minorista-Mayorista-Empresarial

    public Cliente (String nombre, int cedula, int telefono, String correo, String tipoCliente) {

    super(nombre, cedula, telefono, correo);
        this.tipoCliente = tipoCliente;
    }

    public String getTipoCliente() {
        return tipoCliente;
    }

    public void setTipoCliente(String tipoCliente) {
        this.tipoCliente = tipoCliente;
    }
}
