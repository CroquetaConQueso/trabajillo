package org.example.modelos;

import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@AllArgsConstructor
@Builder
public class Cuenta {
    private static Long idContador;
    private Long idCuenta;
    private String nombre;
    private String pass;
    private String iban;
    private String email;
    private BigDecimal cantidad;
}
