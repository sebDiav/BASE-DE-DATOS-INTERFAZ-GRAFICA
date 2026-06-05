import javax.swing.*;
import dao.JuegosDAO;
import model.Juegos;
import java.util.Date;

public class Tabla {
    private JuegosDAO dao = new JuegosDAO();
    private JPanel Pantalla;
    private JPanel ID;
    private JLabel id;
    private JTextField txtId;
    private JPanel NOMBRE;
    private JLabel nombre;
    private JTextField txtNombre;
    private JPanel GENERO;
    private JLabel genero;
    private JComboBox<String> generlist;
    private JPanel FECHA;
    private JLabel fecha;
    private JTextField txtFecha;
    private JPanel VENTAS;
    private JLabel ventas;
    private JTextField txtVentas;
    private JPanel GANACIAS;
    private JLabel ganancias;
    private JTextField txtGanancias;
    private JPanel PREMIOS;
    private JLabel premios;
    private JTextField txtPremios;
    private JPanel Botones;
    private JButton btLista;
    private JButton btID;
    private JButton btNuevoJ;
    private JButton btGenero;
    private JButton btVentas;
    private JButton btEliminar;
    private JButton btSalir;
    private JButton btExportar;
    private JTextArea RESULTADOS;
    private JScrollPane AREA_VISUAL;

    public Tabla() {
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

        for (String genero : generos) {
            generlist.addItem(genero);
        }
        //BOTON PARA ACTUALIZAR LAS VENTAS DE UN JUEGO POR SU ID
        btVentas.addActionListener(e -> {
            if(txtId.getText().trim().isEmpty() ||
            txtVentas.getText().trim().isEmpty()){
                JOptionPane.showMessageDialog(null, "Por favor ingrese un ID");
                return;
            }
            try{
                int id=Integer.parseInt(txtId.getText());
                int ventas=Integer.parseInt(txtVentas.getText());
                System.out.println("ID ingresados: " + id);
                System.out.println("Ventas ingresados: " + ventas);

                dao.actualizarventas(id, ventas);
                JOptionPane.showMessageDialog(null, "Se han actualizado las ventas con exito");
            } catch (Exception ex){
                JOptionPane.showMessageDialog(null, ex.toString());
            }
        });

        //BOTON PARA FILTRAR LA LISTA POR GENEROS
        btGenero.addActionListener(e -> {

            Object seleccionado = generlist.getSelectedItem();

            System.out.println("Seleccionado: " + seleccionado);

            if (seleccionado == null) {
                JOptionPane.showMessageDialog(
                        null,
                        "No hay ningún género seleccionado"
                );
                return;
            }

            String genero = seleccionado.toString();

            RESULTADOS.setText(
                    dao.filtrargenero(genero)
            );
        });
        //BOTON PARA BUSCAR JUEGO POR SU ID
        btID.addActionListener(e ->{
            if (txtId.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(
                        null, "INGRESE EL ID"
                );
                return;
            }
            try {

                int id = Integer.parseInt(txtId.getText());
                RESULTADOS.setText(dao.buscarjuego(id));
            }catch (Exception ex) {
            JOptionPane.showMessageDialog(
                    null,"EL ID DEBE SER UN NUMERO ENTERO"
            );
            }
            //BOTON PARA ADICIONAR JUEGO
                });
        btNuevoJ.addActionListener(e -> {
            if (txtNombre.getText().trim().isEmpty() ||
                    txtFecha.getText().trim().isEmpty() ||
                    txtVentas.getText().trim().isEmpty() ||
                    txtGanancias.getText().trim().isEmpty() ||
                    txtPremios.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(
                        null,"LLENA TODOS LOS CAMPOS ANTES DE CARGAR EL JUEGO NUEVO",
                        "ERROR",
                        JOptionPane.WARNING_MESSAGE
                );
                return;

            }

            try {

                String nombre = txtNombre.getText();

                String genero =
                        generlist.getSelectedItem().toString();

                Date fecha =
                        java.sql.Date.valueOf(txtFecha.getText());

                int ventas =
                        Integer.parseInt(txtVentas.getText());

                double ganancias =
                        Double.parseDouble(txtGanancias.getText());

                int premios =
                        Integer.parseInt(txtPremios.getText());


                dao.ingresarJuego(
                        nombre,
                        genero,
                        fecha,
                        ventas,
                        ganancias,
                        premios);

                JOptionPane.showMessageDialog(
                        null,
                        "NUEVO JUEGO AGREGADO"
                );

            } catch (Exception ex) {

                ex.printStackTrace();

                JOptionPane.showMessageDialog(
                        null,
                        ex.toString()
                );
            }
        });

        btLista.addActionListener(e -> {


            RESULTADOS.setText(
                    dao.listarTodos()
            );
        });
    }
    public JPanel getPantalla() {
        return Pantalla;
    }

}

