import Crontoller.Controlador;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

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
    private Controlador controlador = new Controlador();

    private JButton btnAbrir;
    private JButton btnNuevo;
    private JButton btnGuardar;
    private JButton btnGuardarComo;
    private JButton btnImprimir;


    public PantallaPrincipal(){createUIComponents();}

    public void createUIComponents() {

        // --- Barra de menu ---
        menuArchivo = new JMenuBar();
        menuDesplegable = new JMenu("Archivo");
        Nuevo = new JMenuItem("Nuevo");
        Abrir = new JMenuItem("Abrir");
        Guardar = new JMenuItem("Guardar");
        GuardarComo = new JMenuItem("Guardar como");
        AcercaDe = new JMenuItem("Acerca de");
        Salir = new JMenuItem("Salir");

        menuDesplegable.add(Nuevo);
        menuDesplegable.add(Abrir);
        menuDesplegable.add(Guardar);
        menuDesplegable.add(GuardarComo);
        menuDesplegable.add(Salir);
        menuDesplegable.add(AcercaDe);
        menuArchivo.add(menuDesplegable);

        // --- Area de texto con scroll ---
        txtArea = new JTextArea();
        JScrollPane scrollTexto = new JScrollPane(txtArea);

        // --- Toolbar ---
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

        // --- Panel principal ---
        // El panel raiz usa BorderLayout para que el toolbar pueda ocupar
        // todo el ancho: menu arriba, toolbar debajo y el texto al centro.
        ventanaPrincipal = new JPanel(new BorderLayout());
        ventanaPrincipal.setPreferredSize(new Dimension(720, 480));

        JPanel zonaSuperior = new JPanel(new BorderLayout());
        zonaSuperior.add(menuArchivo, BorderLayout.NORTH);
        zonaSuperior.add(tool, BorderLayout.SOUTH);

        ventanaPrincipal.add(zonaSuperior, BorderLayout.NORTH);
        ventanaPrincipal.add(scrollTexto, BorderLayout.CENTER);

        Controlador control = new Controlador();
        control.cargarFichero(Abrir,txtArea);
        control.setNuevo(Nuevo,txtArea);
        control.guardar(Guardar,txtArea);
        control.guardarComo(GuardarComo,txtArea);
        control.acercaDe(AcercaDe);
        control.salir(Salir,txtArea);
        control.imprimir(btnImprimir,txtArea);
        control.configurarCierreVentana(this,txtArea);


        // Los botones del toolbar lanzan la misma accion que su menu.
        btnAbrir.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Abrir.doClick();
                //control.cargarFichero(Abrir,txtArea);
            }
        });
        btnNuevo.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Nuevo.doClick();
            }
        });
        btnGuardar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Guardar.doClick();
            }
        });
        btnGuardarComo.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                GuardarComo.doClick();
            }
        });
    }

    public static void main(String[] args) {
        PantallaPrincipal frame = new PantallaPrincipal();
        frame.setContentPane(frame.ventanaPrincipal);

        frame.setTitle("PantallaPrincipal");
        frame.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
