package org.example.menus;

import lombok.AllArgsConstructor;

import java.util.Scanner;

@AllArgsConstructor
public class MenuPrincipal {
    private final Scanner entrada;

    public void menu(){
        System.out.println("1.Cuentas");
        System.out.println("2.Productos");
        System.out.println("3.Salir");
    }

    public void opcionesMenu(){
        int respuestaSwi;
        do {
            menu();
            System.out.print("Opción: ");
            respuestaSwi = entrada.nextInt();

            switch (respuestaSwi){
                case 1:
                    MenuCuentas.opcionesCuenta();
                    break;
                case 2:
                    MenuProductos.opcionesProducto();
                    break;
                case 3:
                    System.out.println("Saliendo del programa...");
                    break;
                default:
                    System.err.println("Debes de introducir un valor encontrado en el menu");
            }
        }while (respuestaSwi != 3);
    }
}
