import dao.JuegosDAO;
import dao.JuegosDAO;

public class Main {

    public static void main(String[] args) {

        JuegosDAO dao = new JuegosDAO();

        dao.ingresarJuego();

        dao.listarTodos();

        dao.buscarjuego(23);
    }
}