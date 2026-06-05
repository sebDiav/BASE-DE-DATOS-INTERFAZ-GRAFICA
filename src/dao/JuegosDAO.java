package dao;
import java.util.Date;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;


public class JuegosDAO {

    // ACTUALIZA LAS VENTAS DE LOS JUEGOS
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

            int filas=ps.executeUpdate();

        } catch (Exception e){
            e.printStackTrace();
        }
    }

    // INGRESAR NUEVOS JUEGOS A LA TABLA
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


    //MUESTRA LA LISTA ACTUAL DE LOS JUEGOS
    public String listarTodos() {
        StringBuilder resultado = new StringBuilder();

        String sql = "SELECT * FROM juegos";

        try {

            Connection conn = Conexion.conectar();

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while(rs.next()) {

                resultado.append(
                                rs.getInt("id")).append(" - ")
                        .append(rs.getString("nombre")).append(" - ")
                        .append(rs.getString("genero")).append(" - ")
                        .append(rs.getDate("fecha_de_salida")).append(" - ")
                        .append(rs.getInt("ventas")).append(" - ")
                        .append(rs.getDouble("ganancias")).append(" - ")
                        .append(rs.getInt("premios"))
                        .append("\n");
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return resultado.toString();
    }

    // BUSCA UN JUEGO POR SU ID
    public String buscarjuego(int idBuscado) {
        String sql = "SELECT * FROM juegos WHERE id=?";
        try {
            Connection conn = Conexion.conectar();
            PreparedStatement ps =
                    conn.prepareStatement(sql);
            ps.setInt(1, idBuscado);

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
              return "ID: " + rs.getInt("id") +
                        "\nNombre: " + rs.getString("Nombre")+
                        "\nGenero: " + rs.getString("Genero")+
                        "\nFecha de Salida: " + rs.getDate("fecha_de_salida")+
                        "\nVentas: " + rs.getInt("ventas")+
                        "\nGanancias: " + rs.getDouble("ganancias")+
                        "\nPremios: "  + rs.getInt("premios");

            } else {
                return "ID NO EXISTENTE EN LA BASE DE DATOS";
            }
        } catch (Exception e) {
        e.printStackTrace();
        return "ERROR";
        }
    }
    // ELIMINA UN JUEGO POR SU ID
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
      // BUSCA LOS JUEGOS POR SU GENERO
      public String filtrargenero(String generoBuscado){
        String sql = "SELECT * FROM juegos WHERE genero=?";
        StringBuilder resultado= new StringBuilder();
        try {
            Connection conn = Conexion.conectar();
            PreparedStatement ps=
                    conn.prepareStatement(sql);
            ps.setString(1, generoBuscado);
            ResultSet rs = ps.executeQuery();
            System.out.print("\nJuegos encontrados:\n");

            while(rs.next()){
                resultado.append("ID")
                        .append(rs.getInt("id"))
                        .append(" | NOMBRE: ")
                        .append(rs.getString("nombre"))
                        .append("| GENERO: ")
                        .append(rs.getString("genero"))
                        .append("| FECHA DE SALIDA: ")
                        .append(rs.getDate("fecha_de_salida"))
                        .append("| VENTAS: ")
                        .append(rs.getInt("ventas"))
                        .append("| GANANCIAS: ")
                        .append(rs.getDouble("ganancias"))
                        .append("|PREMIOS: ")
                        .append(rs.getInt("premios"))
                        .append("\n.............\n");
            }
            if(resultado.length() == 0){
                return "!HAY UNA LISTA DE GENEROS¡";
            }
            return resultado.toString();
        }catch (Exception e) {
            e.printStackTrace();
            return "ALGO ANDA MAL";
      }
    }
}