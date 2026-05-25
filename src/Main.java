import dao.JuegosDAO;
import dao.JuegosDAO;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        JuegosDAO dao = new JuegosDAO();

        Scanner sc = new Scanner(System.in);
        String[] generos= {
                "Accion",

                "Accion RPG",

                "Aventura",

                "Aventura Grafica",

                "Beat em up",

                "Carreras",

                "Hack and Slash",

                "Peleas",

                "Plataformas",

                "Puzzle",

                "Recopilacion",

                "RPG",

                "RPG Horror",

                "Shoot em up",

                "Shooter",

                "Survival Horror"
        };
        System.out.println("===GENEROS DISPONIBLES===");
        for(int i=0;i<generos.length;i++){
            System.out.println((i+1)+"."+generos[i]);
        }
        System.out.println("\nSeleccione genero: ");
        int opcion=sc.nextInt();
        if(opcion>=1 && opcion<=generos.length){
            String genero=generos[opcion-1];
            System.out.println(
                    "\nGenero elegido: " + genero);
            dao.filtrargenero(genero);

        }else {
            System.out.println("que es ese genero herman@");
        }

        dao.ingresarJuego();

        dao.buscarjuego(23);

        dao.actualizarventas(1, 2000000);

        dao.eliminarJuego(2);

        dao.listarTodos();
    }
}