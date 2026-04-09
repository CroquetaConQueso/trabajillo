package org.example.menus;

import lombok.AllArgsConstructor;
import org.example.servicios.ServicioProducto;

import java.util.Scanner;

@AllArgsConstructor
public class MenuProductos {
    private final Scanner entrada;
    private final ServicioProducto servicioProducto;

    public void menu(){
        System.out.println("1. Crear Producto");
        System.out.println("2. Modificar Producto");
        System.out.println("3. Listar Productos");
        System.out.println("4. Listar Producto");
        System.out.println("5. Borrar Producto");
        System.out.println("6. Salir");
    }

    public void opcionesProductos(){
        int respuestaSwi;
        do {
            menu();
            System.out.print("Escoge una opción: ");
            respuestaSwi = entrada.nextInt();

            switch (respuestaSwi){
                case 1:
                    servicioProducto.crearProducto();
                    break;
                case 2:
                    servicioProducto.modificarProducto();
                    break;
                case 3:
                    servicioProducto.listarProductos();
                    break;
                case 4:
                    servicioProducto.listarProducto();
                    break;
                case 5:
                    servicioProducto.eliminarProducto();
                    break;
                case 6:
                    System.out.println("Volviendo al menú principal...");
                    break;
                default:
                    System.err.println("Debes de introducir un valor encontrado en el menu");
            }
        }while (respuestaSwi != 6);
    }

    // Static method to match MenuPrincipal expectations
    public static void opcionesProducto(){
        // This is a placeholder - the actual implementation will need proper dependency injection
        System.err.println("Error: MenuProductos.opcionesProducto() needs to be called with proper dependencies");
    }
}
