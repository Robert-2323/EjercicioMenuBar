package Crontoller;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.awt.print.PrinterException;
import java.awt.print.PrinterJob;
import java.io.*;
import java.nio.file.Path;
import java.nio.file.Paths;

public class Controlador {
    private String rutaPrevia;
    // Ultimo contenido que se ha abierto o guardado, para saber si hay cambios
    private String contenidoGuardado = "";

    public Controlador() {}

    public void cargarFichero(JMenuItem Abrir,JTextArea txtArea){
        Abrir.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Path ruta= Paths.get("").toAbsolutePath();
                File carpetaDefecto=new File(ruta.toString());
                JFileChooser chooser=new JFileChooser(carpetaDefecto);

                int opcion=chooser.showOpenDialog(null);

                if (opcion== JFileChooser.APPROVE_OPTION){
                    File elegido=chooser.getSelectedFile();
                    rutaPrevia=elegido.getAbsolutePath();

                    try (BufferedReader reader=new BufferedReader(new FileReader(elegido))){
                        String line;
                        txtArea.setText("");
                        while ((line= reader.readLine())!=null){
                            txtArea.append(line+"\n");
                        }
                        contenidoGuardado=txtArea.getText();
                    } catch (IOException ex) {
                        JOptionPane.showMessageDialog(null,"ERROR AL ABRIR EL FICHERO"+ex.getMessage());
                    }
                }
            }
        });

    }

    public void setNuevo(JMenuItem Nuevo,JTextArea txtArea){
        Nuevo.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                txtArea.setText("");
                contenidoGuardado="";
                rutaPrevia=null;
            }
        });
    }

    public void guardar(JMenuItem Guardar,JTextArea txtArea){
        Guardar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                guardarDocumento(txtArea);
            }
        });
    }

    // Guarda en la ruta actual. Si no hay ruta (documento nuevo) pide donde guardar.
    public boolean guardarDocumento(JTextArea txtArea){
        if (rutaPrevia==null && txtArea.getText().trim().isEmpty()){
            JOptionPane.showMessageDialog(null,"No se puede guardar el documento porque no hay documento cargado");
            return false;
        }
        if (rutaPrevia==null){
            return guardarComoDocumento(txtArea);
        }
        try (BufferedWriter bw=new BufferedWriter(new FileWriter(rutaPrevia))){
            bw.write(txtArea.getText());
            contenidoGuardado=txtArea.getText();
            JOptionPane.showMessageDialog(null,"Archivo guardado correctamente");
            return true;
        }catch (IOException ex){
            JOptionPane.showMessageDialog(null,"ERROR AL GUARDAR EL FICHERO"+ex.getMessage());
            return false;
        }
    }

    public void guardarComo(JMenuItem GuardarComo,JTextArea txtArea){
        GuardarComo.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                guardarComoDocumento(txtArea);
            }
        });
    }

    public boolean guardarComoDocumento(JTextArea txtArea){
        String contenidoTxtArea=txtArea.getText();


        Path ruta= Paths.get("").toAbsolutePath();
        File carpetaDefecto=new File(ruta.toString());
        JFileChooser chooser=new JFileChooser(carpetaDefecto);

        int opcion=chooser.showSaveDialog(null);

        if (opcion!= JFileChooser.APPROVE_OPTION){
            return false;
        }

        File archivo=chooser.getSelectedFile();
        if (!archivo.getName().toLowerCase().endsWith(".txt")) {
            archivo = new File(archivo.getAbsolutePath() + ".txt");
        }

        if (archivo.exists()) {
            int confirmar = JOptionPane.showConfirmDialog(
                    null,
                    "El archivo ya existe. ¿Deseas sobrescribirlo?",
                    "Sobreescribir",
                    JOptionPane.YES_NO_OPTION
            );
            if (confirmar != JOptionPane.YES_OPTION) {
                return false;
            }
        }
        try (BufferedWriter bw=new BufferedWriter(new FileWriter(archivo))){
            bw.write(contenidoTxtArea);
            rutaPrevia=archivo.getAbsolutePath();
            contenidoGuardado=contenidoTxtArea;
            JOptionPane.showMessageDialog(null, "Archivo guardado en:\n" + archivo.getAbsolutePath());
            return true;
        }catch (IOException ex){
            JOptionPane.showMessageDialog(null,"ERROR AL GUARDAR EL FICHERO"+ex.getMessage());
            return false;
        }
    }

    public void imprimir(JButton btnImprimir,JTextArea txtArea){
        btnImprimir.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (txtArea.getText().trim().isEmpty()){
                    JOptionPane.showMessageDialog(null,"No hay ningun documento para imprimir");
                    return;
                }

                PrinterJob job=PrinterJob.getPrinterJob();
                job.setJobName("Documento");
                job.setPrintable(txtArea.getPrintable(null,null));

                // Muestra la ventana emergente para elegir impresora y opciones
                if (job.printDialog()){
                    try {
                        job.print();
                        JOptionPane.showMessageDialog(null,"Documento enviado a la impresora correctamente");
                    } catch (PrinterException ex) {
                        JOptionPane.showMessageDialog(null,"ERROR AL IMPRIMIR EL DOCUMENTO"+ex.getMessage());
                    }
                }
            }
        });
    }

    public boolean hayCambiosSinGuardar(JTextArea txtArea){
        return !txtArea.getText().equals(contenidoGuardado);
    }

    // Controla el boton X de la ventana.
    public void configurarCierreVentana(JFrame frame,JTextArea txtArea){
        frame.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        frame.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                if (confirmarSalida(frame,txtArea)){
                    System.exit(0);
                }
            }
        });
    }

    // Devuelve true si se puede cerrar. Si hay cambios sin guardar ofrece guardarlos.
    public boolean confirmarSalida(Component duenio,JTextArea txtArea){
        if (hayCambiosSinGuardar(txtArea)){
            int opcion=JOptionPane.showConfirmDialog(
                    null,
                    "Hay cambios sin guardar.\n¿Desea guardar el documento antes de salir?",
                    "SALIR",
                    JOptionPane.YES_NO_CANCEL_OPTION,
                    JOptionPane.WARNING_MESSAGE
            );
            if (opcion==JOptionPane.CANCEL_OPTION || opcion==JOptionPane.CLOSED_OPTION){
                return false;
            }
            if (opcion==JOptionPane.YES_OPTION){
                return guardarDocumento(txtArea);
            }
            return true; // Ha elegido No: salir sin guardar
        }

        int eleccion=JOptionPane.showConfirmDialog(duenio,"¿Seguro que quiere salir?","SALIR",JOptionPane.YES_NO_OPTION);
        return eleccion==JOptionPane.YES_OPTION;
    }

    public void acercaDe(JMenuItem AcercaDe ){
        AcercaDe.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(null,"Este programa ha sido creado por Roberto Rodríguez Riaza");
            }
        });
    }

    public void salir(JMenuItem Salir,JTextArea txtArea){
        Salir.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (confirmarSalida(SwingUtilities.getWindowAncestor(txtArea),txtArea)){
                    System.exit(0);
                }
            }
        });
    }
}
