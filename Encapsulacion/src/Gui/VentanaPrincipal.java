package Gui;

import javax.swing.*;
import java.awt.event.*;
import Clases.ModeloDatos;

public class VentanaPrincipal extends JFrame {

    private ModeloDatos modelo;

    public VentanaPrincipal() {

        modelo = new ModeloDatos();

        setTitle("Sistema Control de Notas");
        setSize(500,300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel lblBienvenida = new JLabel(
            "Bienvenido al Sistema de Control de Notas",
            SwingConstants.CENTER
        );

        add(lblBienvenida);

        JMenuBar menuBar = new JMenuBar();

        JMenu menu = new JMenu("Opciones");

        JMenuItem itemRegistrar = new JMenuItem("Registrar Estudiante");
        JMenuItem itemLista = new JMenuItem("Consultar Lista");
        JMenuItem itemAcerca = new JMenuItem("Acerca de");

        menu.add(itemRegistrar);
        menu.add(itemLista);
        menu.add(itemAcerca);

        menuBar.add(menu);
        setJMenuBar(menuBar);


        itemRegistrar.addActionListener(e ->
            new VentanaPromedio(modelo).setVisible(true)
        );

        itemLista.addActionListener(e ->
            new VentanaLista(modelo).setVisible(true)
        );

        itemAcerca.addActionListener(e ->
            new AcercaDeDialog(this).setVisible(true)
        );
    }
}

