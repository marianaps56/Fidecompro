/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.fidecompro;
import java.util.ArrayList;
import javax.swing.JOptionPane;
/**
 *
 * Clase principal del sistema FideCompro
 */
public class Fidecompro {

        // Arreglos
        public static ArrayList<Usuario> usuarios = new ArrayList<>();
        public static ArrayList<Cliente> clientes = new ArrayList<>();
        public static ArrayList<Producto> productos = new ArrayList<>();
   
        public static void main(String[] args) {

        // Usuarios registrados (de prueba)
        usuarios.add(new Usuario("Fiorella Flores", 117680345, 85796723,"fiore.fl@gmail.com", "fiore","1234"));
        usuarios.add(new Usuario("Daniel López", 112983914, 87854718,"danilo28@gmail.com", "danilo","5678"));

        // Clientes registrados (de prueba)
        clientes.add(new Cliente("Luis Mora", 14898342, 88843186,"luisb56@gmail.com","Minorista"));
        clientes.add(new Cliente("Marta García", 117964352, 78890016,"marga.54@gmail.com","Mayorista"));
         
        //Productos registrados (de prueba)
        productos.add(new Producto("AT34562", "Frijoles", "Alimento", 2000, 100));
        productos.add(new Producto("HI45671", "Acondicionador", "Higiene", 5200, 50));
        productos.add(new Producto("CP87922", "Comida para perro", "Mascotas", 23500, 20));
        productos.add(new Producto("PR13789", "Pan", "Panadería y repostería", 1300, 8));

        int opcion;

        do {
            // Mostrar menú de inicio del usuario
            opcion = Integer.parseInt(JOptionPane.showInputDialog(
                    null,
                    "******** FIDECOMPRO ********\n\n"
                    + "1. Iniciar sesión\n"
                    + "2. Registrar nuevo usuario\n"
                    + "3. Salir\n\n"
                    + "Por favor seleccione una opción:",
                    "Inicio de sesión",
                    JOptionPane.INFORMATION_MESSAGE));

            switch (opcion) {
                //El usuario ya está registrado en el sistema tal como Fiorella Flores o Daniel López
                case 1:
                    iniciarSesion();
                    menuPrincipal();
                    break;
                //El usuario/vendededor tiene que registrar sus datos
                case 2:
                    registrarUsuario();
                    menuPrincipal();
                    break;
                //Salir del sistema
                case 3:   
                    break;
                    
                //El usuario ingreso un número inválido
                default:
                    JOptionPane.showMessageDialog(null,"Opción inválida. Inténte de nuevo.");

            }

        } while (opcion != 3);

    }

        //**************
        // Registrar un nuevo usuario
        //**************
        public static void registrarUsuario() {

            String nombre = JOptionPane.showInputDialog("Ingrese su nombre:");
        
            int cedula = Integer.parseInt(JOptionPane.showInputDialog("Ingrese su cédula:"));
        
            int telefono = Integer.parseInt(JOptionPane.showInputDialog("Ingrese su teléfono:"));
        
            String correo = JOptionPane.showInputDialog("Ingrese su correo:");

            String usuario = JOptionPane.showInputDialog("ingrese su usuario:");
        
            String contrasena = JOptionPane.showInputDialog("Ingrese su contraseña:");

            //Se crea un nuevo usuario con los nuevos datos ingresados en el sistema
            Usuario nuevo = new Usuario(nombre, cedula, telefono, correo, usuario, contrasena);
            
            //Se agrega el usuario al arreglo Usuarios
            usuarios.add(nuevo);
            
            //Se le confirma al usuario que los datos se registraron correctamente.
            JOptionPane.showMessageDialog(null,"Usuario registrado correctamente.");
            
        }

        //**************
        // Inicio de sesión
        //**************
        public static void iniciarSesion() {
            
             
            if (usuarios.isEmpty()) {

                JOptionPane.showMessageDialog(null,"No existen usuarios registrados.");

                return;
            
             }

            String usuario = JOptionPane.showInputDialog("Ingrese el usuario:");

            String password = JOptionPane.showInputDialog("Ingrese su contraseña:");

            boolean encontrado = false;

            //Se verifica en la lista Usuarios si los datos ingresados coinciden con lo que ingreso el usuario
            for (Usuario u : usuarios) {

                if (u.login(usuario, password)) {

                    encontrado = true;

                    JOptionPane.showMessageDialog(null,"Bienvenido(a) a Fidecompro");

                    break;

                }

            }

            if (!encontrado) {

                JOptionPane.showMessageDialog(null,"Usuario o contraseña incorrectos.");

            }
        
        } 
        
        //Una vez que el usuario complete el inicio de sesión puede continuar al menú principal
        public static void menuPrincipal() {

            int opcionMenu;

            do {

                opcionMenu = Integer.parseInt(JOptionPane.showInputDialog(
                null,
                "******** MENÚ PRINCIPAL ********\n\n"
                + "1. Registrar Cliente\n"
                + "2. Registrar Producto\n"
                + "3. Mostrar Inventario\n"
                + "4. Crear Factura\n"
                + "5. Cerrar Sesión\n",
                "MENÚ PRINCIPAL",
                JOptionPane.INFORMATION_MESSAGE));

            switch (opcionMenu) {

            case 1:
                // Solicita los datos del cliente
                String nombre = JOptionPane.showInputDialog("Ingrese el nombre del cliente:");
                int cedula = Integer.parseInt(JOptionPane.showInputDialog("Ingrese la cédula del cliente:"));
                int telefono = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el teléfono del cliente:"));
                String correo = JOptionPane.showInputDialog("Ingrese el correo del cliente:");
                String tipo = JOptionPane.showInputDialog(
                "Ingrese el tipo del cliente:\n"
                + "1. Minorista\n"
                + "2. Mayorista\n"
                + "3. Empresarial"
                );

                // Convierte la opción a texto
                String tipoCliente = "";

                switch(tipo) {
                case "1":
                    tipoCliente = "Minorista";
                    break;

                case "2":
                    tipoCliente = "Mayorista";
                    break;

                case "3":
                    tipoCliente = "Empresarial";
                    break;

                default:
                    tipoCliente = "No definido";
            }

                // Crea el objeto Cliente
                Cliente cliente = new Cliente(nombre, cedula, telefono, correo, tipoCliente);

                // Guarda cliente en el arreglo
                clientes.add(cliente);

                JOptionPane.showMessageDialog(null,"Cliente registrado correctamente.");
            
                break;

            case 2:
                
                //Se agregan los productos en el inventario.
                String codigo = JOptionPane.showInputDialog("Ingrese el código del producto:");
                String nombreProducto = JOptionPane.showInputDialog("Ingrese el nombre del producto:");

                String categoria = JOptionPane.showInputDialog(
                null,
                "Indique la categoría del producto:\n"
                + "1. Alimentos\n"
                + "2. Bebidas\n"
                + "3. Frutas y verduras\n"
                + "4. Carnes y embutidos\n"
                + "5. Lácteos\n"
                + "6. Panadería y repostería\n"
                + "7. Higiene personal\n"
                + "8. Bebés\n"
                + "9. Mascotas\n"
                + "10. Limpieza\n",
                "CATEGORÍAS",
                JOptionPane.INFORMATION_MESSAGE);

                String categoriaProducto = "";

                switch(categoria) {

                case "1":
                    categoriaProducto = "Alimentos";
                    break;

                case "2":
                    categoriaProducto = "Bebidas";
                    break;

                case "3":
                    categoriaProducto = "Frutas y verduras";
                    break;

                case "4":
                    categoriaProducto = "Carnes y embutidos";
                    break;
                    
                case "5":
                    categoriaProducto = "Lácteos";
                    break;
                
                case "6":
                    categoriaProducto = "Panadería y repostería";
                    break;
                
                case "7":
                    categoriaProducto = "Higiene personal";
                    break;
                    
                case "8":
                    categoriaProducto = "Bebés";
                    break;
                    
                case "9":
                    categoriaProducto = "Mascotas";
                    break;
                    
                case "10":
                    categoriaProducto = "Limpieza";
                    break;
                     
                default:
                    categoriaProducto = "Sin categoría";
                }

                double precio = Double.parseDouble(JOptionPane.showInputDialog("Precio:"));

                int cantidad = Integer.parseInt(JOptionPane.showInputDialog("Cantidad en inventario:"));

                //Se crea el productos con los datos ingresados por el usuario
                Producto producto = new Producto(codigo, nombreProducto, categoriaProducto, precio, cantidad);

                productos.add(producto);

                JOptionPane.showMessageDialog(null,"Producto registrado correctamente.","Registro Exitoso",
                JOptionPane.INFORMATION_MESSAGE);

                break;

            case 3:
                
                //Se muestra el inventario
                if (productos.isEmpty()) {

                JOptionPane.showMessageDialog(null, "No hay productos registrados en el sistema.");

                } else {

                String inventario = "******** INVENTARIO ********\n\n";

                for (Producto productoLista : productos) {

                    inventario += productoLista.mostrarProducto() + "\n";
                }

                JOptionPane.showMessageDialog(null, inventario);
                }

                break;

            case 4:
                //Se crea la factura
                
                // Primero se selecciona el respectivo cliente 
                String listaClientes = "";

                for (int i = 0; i < clientes.size(); i++) {
                listaClientes += i + ". " + clientes.get(i).getNombre() + "\n";
                }

                int indiceCliente = Integer.parseInt(JOptionPane.showInputDialog("Seleccione un cliente:\n\n" + listaClientes));

                Cliente clienteSeleccionado = clientes.get(indiceCliente);

                // Se crea la factura
                Factura factura = new Factura(clienteSeleccionado);

                boolean continuar = true;

                while (continuar) {

                    // Mostrar productos
                    String listaProductos = "";

                    for (int i = 0; i < productos.size(); i++) {

                        Producto p = productos.get(i);

                        listaProductos += i + ". "
                        + p.getNombreProducto()
                        + " - ₡" + p.getPrecio()
                        + " (Disponibles: " + p.getCantidadInventario() + ")\n";
                    }

                    
                    // Seleccionar el producto
                    int indiceProducto = Integer.parseInt(JOptionPane.showInputDialog("Seleccione un producto:\n\n" + listaProductos));

                    Producto productoSeleccionado = productos.get(indiceProducto);

                    // Solicitar la cantidad del producto
                    int cantidadInventario = Integer.parseInt(JOptionPane.showInputDialog("Cantidad:"));

                   // Verificar inventario
                    if (cantidadInventario <= productoSeleccionado.getCantidadInventario()) {

                    // Descontar producto en el inventario
                    productoSeleccionado.setCantidadInventario(productoSeleccionado.getCantidadInventario() - cantidadInventario);

                    //Agregar el producto a la factura
                    factura.agregarProducto(productoSeleccionado, cantidadInventario);

                    int opcion = JOptionPane.showConfirmDialog(null,"¿Desea agregar otro producto?","Factura",JOptionPane.YES_NO_OPTION);

                    if (opcion == JOptionPane.NO_OPTION) {
                        continuar = false;
                    }

                    } else {

                        JOptionPane.showMessageDialog(null, "No hay suficiente inventario.");
                        }
                    }

                    JOptionPane.showMessageDialog(null, factura.mostrarFactura());

                    break;

            case 5:
                //Salir al menú del inicio
                break;

            default:
                JOptionPane.showMessageDialog(null, "Opción inválida.");
        }

    } while (opcionMenu != 5);

}
    
}




  
