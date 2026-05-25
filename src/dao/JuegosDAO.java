package dao;
import java.util.Date;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class JuegosDAO {
    public void actualizarventas (int idJuego, int nuevasVentas){
        String sql = """
                UPDATE juegos
                SET ventas = ?
                WHERE id= ?
                """;
        try {
            Connection conn = Conexion.conectar();
            PreparedStatement ps=
                    conn.prepareStatement(sql);
            ps.setInt(1, nuevasVentas);
            ps.setInt(2, idJuego);
            ps.executeUpdate();

            System.out.println("ventas actualizadas");


        } catch (Exception e){
            e.printStackTrace();
        }
    }



    public void ingresarJuego(String Nombre,String Genero, Date fecha_de_salida, int ventas, Double ganancias, int premios) {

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

            ps.setString(1,Nombre);
            ps.setString(2,Genero);
            ps.setDate(3,new java.sql.Date(fecha_de_salida.getTime()));
            ps.setInt(4, ventas);
            ps.setDouble(5, ganancias);
            ps.setInt(6,premios);

            ps.executeUpdate();

            System.out.println("NUEVO JUEGO INGRESADO ");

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
                                rs.getDate("fecha_de_salida") + " - " + " VENTAS:  " +
                                rs.getInt("ventas") + " - " + "GANANCIAS:  " +
                                rs.getInt("ganancias" ) + " - " + " PREMIOS: " + rs.getInt("premios"));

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
        e.printStackTrace();
        }
    }
    public void eliminarJuego(int idJuego) {

        String sql = "DELETE FROM juegos WHERE id = ?";

        try {

            Connection conn = Conexion.conectar();

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ps.setInt(1, idJuego);

            ps.executeUpdate();

            System.out.println("Juego eliminado");

        } catch (Exception e) {

            e.printStackTrace();
        }
      }
      public void filtrargenero(String generoBuscado){
        String sql = "SELECT * FROM juegos WHERE genero=?";
        try {
            Connection conn = Conexion.conectar();
            PreparedStatement ps=
                    conn.prepareStatement(sql);
            ps.setString(1, generoBuscado);
            ResultSet rs = ps.executeQuery();
            System.out.print("\nJuegos encontrados:\n");
            while(rs.next()){
                System.out.println(
                        rs.getInt("id") + " - " + rs.getString("nombre") + (" - ") +
                        rs.getString("genero"));

            }
        }catch (Exception e) {
            e.printStackTrace();
      }
    }
}