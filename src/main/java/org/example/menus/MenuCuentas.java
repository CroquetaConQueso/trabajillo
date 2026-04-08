package org.example.menus;

import lombok.AllArgsConstructor;
import org.example.repositorios.RepoCuenta;
import org.example.servicios.ServicioCuenta;

import java.util.Scanner;

@AllArgsConstructor
public class MenuCuentas {
    private final Scanner entrada;
    private final ServicioCuenta servicioCuenta;

    public void menu(){
        System.out.println("1. Crear Cuenta");
        System.out.println("2. Modificar Cuenta");
        System.out.println("3. Listar Cuentas");
        System.out.println("4. Listar Cuenta");
        System.out.println("5. Borrar Cuenta");
        System.out.println("6. Salir");
    }

    public void opcionesCuentas(){
        int respuestaSwi;
        do {
            System.out.print("Escoge una opción: ");
            respuestaSwi = entrada.nextInt();

            switch (respuestaSwi){
                case 1:
                    servicioCuenta.crearCuenta();
                    break;
                case 2:
                    //..
                    break;
                case 3:
                    servicioCuenta.listarCuentas();
                    break;
                case 4:
                    servicioCuenta.listarCuenta();
                    break;
                case 5:
                    servicioCuenta.eliminarCuenta();
                    break;
                default:
                    System.err.println("Debes de introducir un valor encontrado en el menu");
            }
        }while (respuestaSwi != 6);
    }
}
