import dao.JuegosDAO;
import java.util.Date;

import java.util.Scanner;
public class Main {

    public static void main(String[] args) {

        JuegosDAO dao = new JuegosDAO();

        Scanner sc = new Scanner(System.in);
        int opcion = 0;
        String[] generos = {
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
        while (opcion != 7) {
            System.out.println("\n====CAPCOM BASE DE DATOS====");
            System.out.println("1. Lista de Juegos");
            System.out.println("2. Buscar un juego por su ID");
            System.out.println("3. ingresar un juego nuevo");
            System.out.println("4. Buscar un juego por su Genero");
            System.out.println("5. Actualizar las ventas");
            System.out.println("6. Eliminar un juego");
            System.out.println("7. Salir");
            System.out.println("Seleccione una opcion");
            opcion = sc.nextInt();
            switch (opcion) {
                case 1:
                    dao.listarTodos();
                    break;
                case 2:
                    System.out.println("Ingrese el ID a buscar");
                    int idBuscar = sc.nextInt();
                    dao.buscarjuego(idBuscar);
                    break;
                case 3:
                    sc.nextLine();
                    System.out.println("Acontinuacion ingrese los datos del juego");
                    System.out.println("Ingrese el nombre del juego: ");
                    String Nombre= sc.nextLine();
                    System.out.println("Ingrese el genero del juego: ");
                    String Genero= sc.nextLine();
                    System.out.println("Ingrese la fecha de salida del juego(AÑO-MES-DIA): ");
                    Date fecha_de_salida = java.sql.Date.valueOf(sc.nextLine());
                    System.out.println("ingrese las ventas actuales del juego: ");
                    int ventas = sc.nextInt();
                    System.out.println("ingrese las ganancias actuales del juego: ");
                    double ganancias = sc.nextDouble();
                    System.out.println("ingrese la premios actuales del juego: ");
                    int premios = sc.nextInt();
                    dao.ingresarJuego(Nombre,Genero, fecha_de_salida, ventas, ganancias, premios);
                    break;
                case 4:
                    System.out.println("===GENEROS DISPONIBLES===");
                    for (int i = 0; i < generos.length; i++) {
                        System.out.println((i + 1) + "." + generos[i]);
                    }
                    System.out.println("\nSeleccione genero: ");
                    int opcionGenero = sc.nextInt();
                    if (opcionGenero >= 1 && opcionGenero <= generos.length) {
                        String genero = generos[opcionGenero - 1];
                        System.out.println(
                                "\nGenero elegido: " + genero);
                        dao.filtrargenero(genero);

                    } else {
                        System.out.println("QUE P#T@S¡?, bobo o que le di una lista ");
                    }
                    break;

                case 5:
                    System.out.print("ID del juegos: ");
                    int idActualizar = sc.nextInt();
                    System.out.print("Nuevas ventas: ");
                    int nuevasventas = sc.nextInt();
                    dao.actualizarventas(idActualizar, nuevasventas);
                    break;
                case 6:
                    System.out.print("ID a eliminar: ");
                    int idEliminar = sc.nextInt();
                    dao.eliminarJuego(idEliminar);
                    break;
                case 7:
                    System.out.print("Hasta luego...");
                    break;

                default:
                    System.out.println("ESA OPCION NO ES VALIDA");
            }
        }
    }
}



