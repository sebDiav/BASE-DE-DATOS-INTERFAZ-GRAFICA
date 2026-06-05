package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {

    public static Connection conectar() {

        Connection conn = null;

        try {

            conn = DriverManager.getConnection(
                    Config.URL,
                    Config.USER,
                    Config.PASSWORD
            );

            System.out.println("Conexion exitosa");

        } catch (SQLException e) {

            System.out.println("Error en la conexion");

            e.printStackTrace();
        }

        return conn;
    }
}