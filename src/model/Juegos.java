package model;

import java.sql.Timestamp;
import java.util.Date;

public class Juegos {
    private int id;
    private String Nombre;
    private String Genero;
    private Date fecha_de_salida;
    private int ventas;
    private double ganancias;
    private int premios;
    private Timestamp creado;

    public Juegos(int id, String Nombre, String Genero, Date fecha_de_salida, int ventas, double ganancias, int premios, Timestamp creador) {
        this.id = id;
        this.Nombre = Nombre;
        this.Genero = Genero;
        this.fecha_de_salida = fecha_de_salida;
        this.ventas = ventas;
        this.ganancias = ganancias;
        this.premios = premios;
        this.creado = creador;
    }
  public int getId(){
        return id;
  }
  public String getNombre(){
        return Nombre;
  }
  public String getGenero(){
        return Genero;
  }
  public Date getfecha_de_salida(){
        return fecha_de_salida;
  }
  public int getventas(){
        return ventas;
  }
  public double getganacias(){
        return ganancias;
  }
  public int premios(){
        return premios;
  }
  public Timestamp getcreador(){
        return creado;
  }
  @Override
  public String toString(){
        return "Juego{" + "id=" + id + ", nombre='" + Nombre + '\'' +
                ", genero='" + Genero + '\'' +
                ", fechaDeSalida=" + fecha_de_salida +
                ", ventas=" + ventas +
                ", ganancias=" + ganancias +
                ", premios=" + premios +
                ", creado=" + creado +
                '}';
  }
}
