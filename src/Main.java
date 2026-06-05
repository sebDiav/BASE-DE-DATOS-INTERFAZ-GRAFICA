import javax.swing.*;

public class Main {

    public static void main(String[] args) {

        JFrame frame = new JFrame("CAPCOM DATABASE");

        Tabla tabla = new Tabla();

        frame.setContentPane(tabla.getPantalla());

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        frame.setSize(1000, 700);

        frame.setLocationRelativeTo(null);

        frame.setVisible(true);
    }
}