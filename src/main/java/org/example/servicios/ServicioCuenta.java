package org.example.servicios;

import lombok.AllArgsConstructor;
import org.example.modelos.Cuenta;
import org.example.repositorios.RepoCuenta;

import java.math.BigDecimal;
import java.util.List;
import java.util.Scanner;
import java.util.UUID;

@AllArgsConstructor
public class ServicioCuenta {
    private final Scanner entrada;
    private final RepoCuenta repoCuenta;
    private static Long idContador = 0L;

    public void crearCuenta(){
        System.out.print("Nombre: ");
        String nombreCu = entrada.nextLine();
        System.out.print("Pass: ");
        String passCu = entrada.nextLine();
        System.out.print("Email: ");
        String emailCu = entrada.nextLine();

        repoCuenta.añadirCuentar(Cuenta.builder().idCuenta(++idContador).nombre(nombreCu).pass(passCu)
                .iban(UUID.randomUUID().toString()).email(emailCu).cantidad(new BigDecimal(0)).build());
    }

    public void listarCuentas(){
        List<Cuenta> listaCue = repoCuenta.tomarCuentas();

        listaCue.stream().forEach(System.out::println);
    }

    public void listarCuenta(){
        System.out.print("ID de la cuenta a eliminar: ");
        Long id = entrada.nextLong();
        Cuenta cu = repoCuenta.obtenerCuenta(id);

        System.out.println("Valores: ");
        System.out.println(cu.toString());
    }
    public void eliminarCuenta(){
        System.out.print("ID de la cuenta a eliminar: ");
        Long id = entrada.nextLong();

        repoCuenta.eliminarCuenta(id);
    }
}
