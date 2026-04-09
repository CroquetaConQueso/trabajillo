package org.example.repositorios;

import org.example.conexion.Conexion;
import org.example.modelos.Cuenta;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * The type Repo cuenta.
 */
public class RepoCuenta implements Repositorio<Cuenta> {

    /**
     * Añadir cuentar.
     *
     * @param cuenta the cuenta
     */
    public void añadirCuentar(Cuenta cuenta) {
        String sql = "INSERT INTO CUENTA (idcuenta, nombre, pass, iban, email, cantidad) values (?, ?, ?, ?, ?, ?)";
        try(Connection conn = Conexion.conexion();
            PreparedStatement pstmnt = conn.prepareStatement(sql)) {

            pstmnt.setLong(1, cuenta.getIdCuenta());
            pstmnt.setString(2, cuenta.getNombre());
            pstmnt.setString(3, cuenta.getPass());
            pstmnt.setString(4, cuenta.getIban());
            pstmnt.setString(5,cuenta.getEmail());
            pstmnt.setBigDecimal(6, cuenta.getCantidad());
            pstmnt.executeUpdate();

        }catch (SQLException sqle){
            System.out.println(sqle.getErrorCode());
        }
    }

    /**
     * Tomar cuentas list.
     *
     * @return the list
     */
    public List<Cuenta> tomarCuentas(){
        List<Cuenta> listaCuentas = new ArrayList<>();

        String sql = "SELECT * FROM CUENTA";
        try(Connection conn = Conexion.conexion();
            PreparedStatement pstmnt = conn.prepareStatement(sql);
            ResultSet rset = pstmnt.executeQuery()){
            while(rset.next()) {
                Cuenta cu = Cuenta.builder().idCuenta(rset.getLong("idcuenta")).nombre(rset.getString("nombre"))
                        .pass(rset.getString("pass")).iban(rset.getString("iban"))
                        .email(rset.getString("email")).cantidad(rset.getBigDecimal("cantidad")).build();
                listaCuentas.add(cu);
            }
        }catch (SQLException sqle){
            System.out.println(sqle.getErrorCode());
        }
        return listaCuentas;
    }

    /**
     * Obtener cuenta cuenta.
     *
     * @param id the id
     * @return the cuenta
     */
    public Cuenta obtenerCuenta(Long id){
        String sql ="SELECT C.* FROM CUENTA AS C WHERE C.idcuenta = ?";
        try(Connection conn = Conexion.conexion();
            PreparedStatement pstmnt = conn.prepareStatement(sql)){
                pstmnt.setLong(1,id);
                try(ResultSet rset = pstmnt.executeQuery()){
                    if(rset.next()){
                        return Cuenta.builder().idCuenta(rset.getLong("idcuenta")).nombre(rset.getString("nombre"))
                                .pass(rset.getString("pass")).iban(rset.getString("iban"))
                                .email(rset.getString("email")).cantidad(rset.getBigDecimal("cantidad")).build();
                    }
            }
        }catch (SQLException sqle){
            System.out.println(sqle.getErrorCode());
        }
        return null;
    }

    /**
     * Eliminar cuenta.
     *
     * @param id the id
     */
    public void eliminarCuenta(Long id){
        String sql = "DELETE FROM CUENTA WHERE idcuenta = ?";
        try(Connection conn = Conexion.conexion();
            PreparedStatement pstmnt = conn.prepareStatement(sql)){
            pstmnt.setLong(1, id);
            pstmnt.executeUpdate();
        }catch (SQLException sqle){
            System.out.println(sqle.getErrorCode());
        }
    }

    // Interface methods implementation
    @Override
    public List<Cuenta> listar() {
        return tomarCuentas();
    }

    @Override
    public Cuenta porId(Long id) {
        return obtenerCuenta(id);
    }

    @Override
    public void guardar(Cuenta cuenta) {
        añadirCuentar(cuenta);
    }

    @Override
    public void eliminar(Long id) {
        eliminarCuenta(id);
    }
}
