import Crontoller.Controlador;


import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.*;
import java.nio.file.Path;
import java.nio.file.Paths;

public class PantallaPrincipal extends JFrame{
    private JPanel ventanaPrincipal;
    private JMenuItem Abrir;
    private JMenuItem Nuevo;
    private JMenuItem Guardar;
    private JMenuItem GuardarComo;
    private JMenuItem AcercaDe;
    private JMenuItem Salir;
    private JMenuBar menuArchivo;
    private JTextArea txtArea;
    private JMenu menuDesplegable;

    private JButton btnAbrir;
    private JButton btnNuevo;
    private JButton btnGuardar;
    private JButton btnGuardarComo;
    private JButton btnImprimir;


    public PantallaPrincipal(){createUIComponents();}

    public void createUIComponents() {

        assert menuArchivo != null;
        menuArchivo.add(menuDesplegable);
        assert menuDesplegable != null;
        menuDesplegable.add(Nuevo);
        menuDesplegable.add(Abrir);
        menuDesplegable.add(Guardar);
        menuDesplegable.add(GuardarComo);
        menuDesplegable.add(Salir);
        menuDesplegable.add(AcercaDe);

        JToolBar tool = new JToolBar();
        btnAbrir = new JButton("Abrir");
        btnNuevo = new JButton("Nuevo");
        btnGuardar = new JButton("Guardar");
        btnGuardarComo = new JButton("Guardar Como");
        btnImprimir = new JButton("Imprimir");
        tool.add(btnAbrir);
        tool.add(btnNuevo);
        tool.add(btnGuardar);
        tool.add(btnGuardarComo);
        tool.add(btnImprimir);



        // Para colocar la JToolBar sin usar GridConstraints (libreria del
        // GUI Designer que no esta en el classpath), pasamos el panel a un
        // BorderLayout estandar: menu arriba, barra debajo y texto al centro.
        JScrollPane scrollTexto =
                (JScrollPane) SwingUtilities.getAncestorOfClass(JScrollPane.class, txtArea);

        ventanaPrincipal.setLayout(new BorderLayout());
        ventanaPrincipal.removeAll();

        JPanel zonaSuperior = new JPanel(new BorderLayout());
        zonaSuperior.add(menuArchivo, BorderLayout.NORTH);
        zonaSuperior.add(tool, BorderLayout.SOUTH);

        ventanaPrincipal.add(zonaSuperior, BorderLayout.NORTH);
        ventanaPrincipal.add(scrollTexto, BorderLayout.CENTER);

        Controlador control = new Controlador();
        control.cargarFichero(Abrir,txtArea,ventanaPrincipal);
        control.setNuevo(Nuevo,txtArea);
        control.guardar(Guardar,txtArea,ventanaPrincipal);
        control.guardarComo(GuardarComo,txtArea,ventanaPrincipal);
        control.acercaDe(AcercaDe,txtArea,ventanaPrincipal);
        control.salir(Salir,ventanaPrincipal);
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("PantallaPrincipal");
        frame.setContentPane(new PantallaPrincipal().ventanaPrincipal);

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setVisible(true);
    }
}
