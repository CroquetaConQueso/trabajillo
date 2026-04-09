package org.example.repositorios;

import lombok.AllArgsConstructor;
import org.example.modelos.Categoria;
import org.example.modelos.Producto;

import java.math.BigDecimal;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * The type Repo prod.
 */
@AllArgsConstructor
public class RepoProd implements Repositorio<Producto> {
    private Connection conn;

    private static Producto crearProducto(ResultSet rs) throws SQLException {
        return Producto.builder().idProducto(rs.getLong(1)).nombre(rs.getString(2))
                .precio(rs.getBigDecimal(3)).fechaRegistro(rs.getDate(4))
                .categoria(new Categoria(rs.getLong(5),rs.getString(6))).build();
    }

    @Override
    public List<Producto> listar() {
        List<Producto> productos = new ArrayList<>();

        try(Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT P.*,C.NOMBRE AS categoria FROM producto AS P" +
                    " INNER JOIN categorias AS C ON (P.categoria_id = C.id_categoria)")){
            while(rs.next()){
                Producto p = crearProducto(rs);

                productos.add(p);
            }
        }catch (SQLException sqle){
            System.err.println(sqle.getErrorCode());
        }

        return productos;
    }
    @Override
    public Producto porId(Long id) {
        Producto prod = null;

        try(PreparedStatement stmnt = conn.prepareStatement("SELECT P.*,C.NOMBRE AS categoria FROM producto AS P" +
                " INNER JOIN categorias AS C ON (P.categoria_id = C.id_categoria) WHERE idproducto = ?")){
            stmnt.setLong(1,id);
            ResultSet rs = stmnt.executeQuery();
            
            if(rs.next()){
                Producto p = crearProducto(rs);
                return p;
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return null;
    }

    @Override
    public void guardar(Producto producto) {
        String sql = null;
        if (producto.getIdProducto() != null && producto.getIdProducto() > 0) {
            sql = "UPDATE PRODUCTO SET nombre=?, precio=?, categoria_id =? WHERE idproducto =?";
        } else{
            sql = "INSERT INTO PRODUCTO (nombre, precio, categoria_id, fecharegistro) VALUES (?,?,?,?)";
        }
        try(PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1,producto.getNombre());
            stmt.setBigDecimal(2,producto.getPrecio());
            stmt.setLong(3, producto.getCategoria().getIdCategoria());

            if(producto.getIdProducto() != null && producto.getIdProducto() > 0){
                stmt.setLong(4,producto.getIdProducto());
            }else{
                stmt.setDate(4,new Date(producto.getFechaRegistro().getTime()));
            }

            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void eliminar(Long id) {
        try(PreparedStatement pstmnt = conn.prepareStatement("DELETE FROM PRODUCTO WHERE idproducto = ?")) {
            pstmnt.setLong(1,id);
            pstmnt.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
