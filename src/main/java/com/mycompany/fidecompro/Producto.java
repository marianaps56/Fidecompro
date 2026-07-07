/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.fidecompro;

/**
 *
 * @author mariana
 */
public class Producto {
    // Atributos
    private String codigo;
    private String nombreProducto;
    private String categoria;
    private double precio;
    private int cantidadInventario;


    // Constructor
    public Producto(String codigo, String nombreProducto, String categoria, double precio, int cantidadInventario) {

        this.codigo = codigo;
        this.nombreProducto = nombreProducto;
        this.categoria = categoria;
        this.precio = precio;
        this.cantidadInventario = cantidadInventario;
    }
    
     // Getters
    public String getCodigo() {
        return codigo;
    }

    public String getNombreProducto() {
        return nombreProducto;
    }

    public String getCategoria() {
        return categoria;
    }

    public double getPrecio() {
        return precio;
    }

    public int getCantidadInventario() {
        return cantidadInventario;
    }


    // Setters
    public void setNombreProducto(String nombreProducto) {
        this.nombreProducto = nombreProducto;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public void setCantidadInventario(int cantidadInventario) {
        this.cantidadInventario = cantidadInventario;
    }
    
    public String mostrarProducto() {

        return "Código: " + codigo +
               "\nNombre: " + nombreProducto +
               "\nCategoría: " + categoria +
               "\nPrecio: ₡" + precio +
               "\nCantidad disponible: " + cantidadInventario +
               "\n-------------------------";
    }

}
