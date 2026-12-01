package Crontoller;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.*;
import java.nio.file.Path;
import java.nio.file.Paths;

public class Controlador {
    private String rutaPrevia;

    public Controlador() {}

    public void cargarFichero(JMenuItem Abrir,JTextArea txtArea,JPanel ventanaPrincipal){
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
            }
        });
    }

    public void guardar(JMenuItem Guardar,JTextArea txtArea,JPanel ventanaPrincipal){
        Guardar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                try (BufferedWriter bw=new BufferedWriter(new FileWriter(rutaPrevia))){
                    bw.write(txtArea.getText());
                    JOptionPane.showMessageDialog(null,"Archivo guardado correctamente");

                }catch (IOException ex){
                    JOptionPane.showMessageDialog(null,"ERROR AL ABRIR EL FICHERO"+ex.getMessage());
                }

            }
        });
    }

    public void guardarComo(JMenuItem GuardarComo,JTextArea txtArea,JPanel ventanaPrincipal){
        GuardarComo.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                String contenidoTxtArea=txtArea.getText();


                Path ruta= Paths.get("").toAbsolutePath();
                File carpetaDefecto=new File(ruta.toString());
                JFileChooser chooser=new JFileChooser(carpetaDefecto);

                int opcion=chooser.showSaveDialog(null);

                if (opcion== JFileChooser.APPROVE_OPTION){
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
                            return;
                        }
                    }
                    try (BufferedWriter bw=new BufferedWriter(new FileWriter(archivo))){
                        bw.write(contenidoTxtArea);
                        JOptionPane.showMessageDialog(null, "Archivo guardado en:\n" + archivo.getAbsolutePath());

                    }catch (IOException ex){
                        JOptionPane.showMessageDialog(null,"ERROR AL GUARDAR EL FICHERO"+ex.getMessage());
                    }
                }
            }
        });
    }

    public void acercaDe(JMenuItem AcercaDe ,JTextArea txtArea,JPanel ventanaPrincipal){
        AcercaDe.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(null,"Este programa ha sido creado por Roberto Rodríguez Riaza");
            }
        });
    }

    public void salir(JMenuItem Salir,JPanel ventanaPrincipal){
        Salir.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int eleccion=JOptionPane.showConfirmDialog(null,"¿Seguro que quiere salir?","SALIR",JOptionPane.YES_NO_OPTION);
                if (eleccion==JOptionPane.YES_OPTION){
                    System.exit(0);
                }

            }
        });
    }
}
