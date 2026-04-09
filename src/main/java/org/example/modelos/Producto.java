package org.example.modelos;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.Date;

@Getter
@Setter
@AllArgsConstructor
@Builder
public class Producto {
    private Long idProducto;
    private String nombre;
    private BigDecimal precio;
    private Date fechaRegistro;
    private Categoria categoria;
}
