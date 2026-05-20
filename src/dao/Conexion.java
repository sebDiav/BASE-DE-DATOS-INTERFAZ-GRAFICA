package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {

    private static final String URL =
            "jdbc:postgresql://ep-summer-shape-aqtm69gc-pooler.c-8.us-east-1.aws.neon.tech/neondb?sslmode=require";

    private static final String USER =
            "neondb_owner";

    private static final String PASSWORD =
            "npg_RQZhfyL4r0YK";

    public static Connection conectar() {

        Connection conn = null;

        try {

            conn = DriverManager.getConnection(
                    URL,
                    USER,
                    PASSWORD
            );

            System.out.println("dao.Conexion exitosa");

        } catch (SQLException e) {

            System.out.println("Error en la  conexion");

            e.printStackTrace();
        }

        return conn;
    }
}