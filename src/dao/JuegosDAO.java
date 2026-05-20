package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class JuegosDAO {



    public void ingresarJuego() {

        String sql = """
                INSERT INTO juegos
                (nombre, genero, fecha_de_salida,
                 ventas, ganancias, premios)
                VALUES (?, ?, ?, ?, ?, ?)
                """;

        try {

            Connection conn = Conexion.conectar();

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ps.setString(1, "Resident Evil Requiem");
            ps.setString(2, "Survival Horror");

            ps.setDate(
                    3,
                    java.sql.Date.valueOf("2026-03-27")
            );

            ps.setInt(4, 7000000);

            ps.setDouble(5, 420000000);

            ps.setInt(6, 4);

            ps.executeUpdate();

            System.out.println("Registro insertado 🚀");

        } catch (Exception e) {

            e.printStackTrace();
        }
    }



    public void listarTodos() {

        String sql = "SELECT * FROM juegos";

        try {

            Connection conn = Conexion.conectar();

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while(rs.next()) {

                System.out.println(
                        rs.getInt("id") + " - " +
                                rs.getString("nombre") + " - " +
                                rs.getString("genero") + " - " +
                                rs.getDate("fecha_de_salida")
                );
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    public void buscarjuego(int idBuscado) {
        String sql = "SELECT * FROM juegos WHERE id=?";
        try {
            Connection conn = Conexion.conectar();
            PreparedStatement ps =
                    conn.prepareStatement(sql);
            ps.setInt(1, idBuscado);

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                System.out.println(
                        "ID: " + rs.getInt("id") +
                                " | Nombre: " + rs.getString("Nombre") +
                                " | Genero: " + rs.getString("Genero") +
                                " | fecha:" + rs.getDate("fecha_de_salida")
                );
            } else {
                System.out.println("juego no encontrado");
            }
        } catch (Exception e) {
        e.printStackTrace();}
    }
    }