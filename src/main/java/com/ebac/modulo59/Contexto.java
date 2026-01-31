package com.ebac.modulo59;

import com.ebac.modulo59.dto.Direccion;
import com.ebac.modulo59.model.DireccionModel;

import java.sql.Connection;
import java.sql.SQLException;

public class Contexto {

    static Connection connection;

    public static void main(String[] args) throws SQLException {
        String url = "jdbc:mysql://localhost:3306/modulo59";
        String user = "root";
        String password = "root";

        MysqlConnection mysqlConnection = new MysqlConnection();
        connection = mysqlConnection.getConnection(url, user, password);

        OperacionConDirecciones();
        connection.close();
    }

    private static void OperacionConDirecciones() throws SQLException {
        /*System.out.println("------- OPERACION CON DIRECCIONES -------");
        Direccion direccion = crearDireccion(4, "Mariano Escobedo", 451, "Querétaro");

        DireccionModel direccionModel = new DireccionModel(connection);
        direccionModel.guardar(direccion);
        Direccion direccionEnDB = direccionModel.obtenerPorId(1);

        System.out.println(direccionEnDB);*/

        DireccionModel direccionModel = new DireccionModel(connection);
        Direccion direccion1 = direccionModel.obtenerPorId(1);
        System.out.println("Domicilio: " + direccion1);
        direccion1.setCalle("Av. Camino Real");
        direccion1.setNumero(133);
        direccionModel.actualizarPorId(direccion1);
        Direccion direccionActualizada = direccionModel.obtenerPorId(1);
        System.out.println("Domicilio Actualizado: " + direccionActualizada);

        direccionModel.eliminarPorId(2);
        Direccion direccion2Eliminado = direccionModel.obtenerPorId(2);
        System.out.println(direccion2Eliminado);
    }

    private static Direccion crearDireccion(int idUsuario, String calle, int numero, String estado) {
        Direccion direccion = new Direccion();
        direccion.setIdUsuario(idUsuario);
        direccion.setCalle(calle);
        direccion.setNumero(numero);
        direccion.setEstado(estado);

        return direccion;
    }


}
