package org.example.servicios;

import lombok.AllArgsConstructor;
import org.example.modelos.Categoria;
import org.example.modelos.Producto;
import org.example.repositorios.RepoProd;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
import java.util.Scanner;

@AllArgsConstructor
public class ServicioProducto {
    private final Scanner entrada;
    private final RepoProd repoProd;

    public void crearProducto() {
        System.out.print("Introduce el nombre del producto: ");
        entrada.nextLine(); // Clear buffer
        String nombre = entrada.nextLine();
        
        System.out.print("Introduce el precio del producto: ");
        BigDecimal precio = entrada.nextBigDecimal();
        
        System.out.print("Introduce el ID de la categoría: ");
        Long categoriaId = entrada.nextLong();
        
        System.out.print("Introduce el nombre de la categoría: ");
        entrada.nextLine(); // Clear buffer
        String categoriaNombre = entrada.nextLine();
        
        Categoria categoria = new Categoria(categoriaId, categoriaNombre);
        
        Producto producto = Producto.builder()
                .nombre(nombre)
                .precio(precio)
                .fechaRegistro(new Date())
                .categoria(categoria)
                .build();
                
        repoProd.guardar(producto);
        System.out.println("Producto creado exitosamente.");
    }

    public void listarProductos() {
        List<Producto> productos = repoProd.listar();
        if (productos.isEmpty()) {
            System.out.println("No hay productos registrados.");
        } else {
            System.out.println("\n=== LISTA DE PRODUCTOS ===");
            for (Producto producto : productos) {
                System.out.println("ID: " + producto.getIdProducto());
                System.out.println("Nombre: " + producto.getNombre());
                System.out.println("Precio: $" + producto.getPrecio());
                System.out.println("Categoría: " + producto.getCategoria().getNombreCategoria());
                System.out.println("Fecha de registro: " + producto.getFechaRegistro());
                System.out.println("------------------------");
            }
        }
    }

    public void listarProducto() {
        System.out.print("Introduce el ID del producto: ");
        Long id = entrada.nextLong();
        
        Producto producto = repoProd.porId(id);
        if (producto != null) {
            System.out.println("\n=== PRODUCTO ENCONTRADO ===");
            System.out.println("ID: " + producto.getIdProducto());
            System.out.println("Nombre: " + producto.getNombre());
            System.out.println("Precio: $" + producto.getPrecio());
            System.out.println("Categoría: " + producto.getCategoria().getNombreCategoria());
            System.out.println("Fecha de registro: " + producto.getFechaRegistro());
        } else {
            System.out.println("No se encontró ningún producto con el ID: " + id);
        }
    }

    public void modificarProducto() {
        System.out.print("Introduce el ID del producto a modificar: ");
        Long id = entrada.nextLong();
        
        Producto producto = repoProd.porId(id);
        if (producto != null) {
            System.out.println("Producto actual: " + producto.getNombre());
            
            System.out.print("Introduce el nuevo nombre del producto: ");
            entrada.nextLine(); // Clear buffer
            String nombre = entrada.nextLine();
            
            System.out.print("Introduce el nuevo precio del producto: ");
            BigDecimal precio = entrada.nextBigDecimal();
            
            System.out.print("Introduce el ID de la nueva categoría: ");
            Long categoriaId = entrada.nextLong();
            
            System.out.print("Introduce el nombre de la nueva categoría: ");
            entrada.nextLine(); // Clear buffer
            String categoriaNombre = entrada.nextLine();
            
            Categoria categoria = new Categoria(categoriaId, categoriaNombre);
            
            Producto productoModificado = Producto.builder()
                    .idProducto(id)
                    .nombre(nombre)
                    .precio(precio)
                    .fechaRegistro(producto.getFechaRegistro()) // Keep original date
                    .categoria(categoria)
                    .build();
                    
            repoProd.guardar(productoModificado);
            System.out.println("Producto modificado exitosamente.");
        } else {
            System.out.println("No se encontró ningún producto con el ID: " + id);
        }
    }

    public void eliminarProducto() {
        System.out.print("Introduce el ID del producto a eliminar: ");
        Long id = entrada.nextLong();
        
        Producto producto = repoProd.porId(id);
        if (producto != null) {
            System.out.println("¿Estás seguro de que quieres eliminar el producto: " + producto.getNombre() + "? (s/n)");
            entrada.nextLine(); // Clear buffer
            String confirmacion = entrada.nextLine();
            
            if (confirmacion.equalsIgnoreCase("s") || confirmacion.equalsIgnoreCase("si")) {
                repoProd.eliminar(id);
                System.out.println("Producto eliminado exitosamente.");
            } else {
                System.out.println("Eliminación cancelada.");
            }
        } else {
            System.out.println("No se encontró ningún producto con el ID: " + id);
        }
    }
}
