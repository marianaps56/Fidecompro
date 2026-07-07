/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.fidecompro;
import java.util.ArrayList;
/**
 *
 *
 */
public class Factura {
    private Cliente cliente;
    private ArrayList<Producto> productos;
    private ArrayList<Integer> cantidades;
    private double total;

    public Factura(Cliente cliente) {

        this.cliente = cliente;
        this.productos = new ArrayList<>();
        this.cantidades = new ArrayList<>();
        this.total = 0;
    }

    public void agregarProducto(Producto producto, int cantidad) {

        productos.add(producto);
        cantidades.add(cantidad);

        total += producto.getPrecio() * cantidad;

        producto.setCantidadInventario(
            producto.getCantidadInventario() - cantidad
        );
    }


    public double calcularTotal() {

        return total;
    }


    public String mostrarFactura() {

    String factura = "******** FACTURA ********\n\n";

    factura += "Cliente: " + cliente.getNombre() + "\n\n";

    for (int i = 0; i < productos.size(); i++) {

        Producto p = productos.get(i);
        int cantidad = cantidades.get(i);

        factura += "Producto: " + p.getNombreProducto()
                + "\nCantidad: " + cantidad
                + "\nPrecio: ₡" + p.getPrecio()
                + "\nSubtotal: ₡" + (p.getPrecio() * cantidad)
                + "\n\n";
    }

    factura += "Total: ₡" + total;

    return factura;
}
}
    
   
