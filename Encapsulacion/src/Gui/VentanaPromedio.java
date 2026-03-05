package Gui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import Clases.*;
import Entidades.Estudiante;

public class VentanaPromedio extends JFrame implements ActionListener {

    private JTextField txtNombre, txtMateria, txtNota1, txtNota2, txtNota3;
    private JLabel lblResultado;
    private JButton btnRegistrar;
    private ModeloDatos modelo;
    private Procesos procesos;

    public VentanaPromedio(ModeloDatos modelo) {

        this.modelo = modelo;
        procesos = new Procesos();

        setTitle("Registrar Estudiante");
        setSize(400,400);
        setLayout(new GridLayout(8,2));

        txtNombre = new JTextField();
        txtMateria = new JTextField();
        txtNota1 = new JTextField();
        txtNota2 = new JTextField();
        txtNota3 = new JTextField();

        btnRegistrar = new JButton("Registrar");
        lblResultado = new JLabel("Resultado:");

        add(new JLabel("Nombre:"));
        add(txtNombre);
        add(new JLabel("Materia:"));
        add(txtMateria);
        add(new JLabel("Nota 1:"));
        add(txtNota1);
        add(new JLabel("Nota 2:"));
        add(txtNota2);
        add(new JLabel("Nota 3:"));
        add(txtNota3);
        add(btnRegistrar);
        add(lblResultado);

        btnRegistrar.addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        try {

            String nombre = txtNombre.getText();
            String materia = txtMateria.getText();

            double n1 = Double.parseDouble(txtNota1.getText());
            double n2 = Double.parseDouble(txtNota2.getText());
            double n3 = Double.parseDouble(txtNota3.getText());

            Estudiante est = new Estudiante(nombre, materia, n1, n2, n3);

            double prom = procesos.calcularPromedio(est);

            if(prom != -1) {

                String resp = modelo.registrarEstudiante(est);

                if(resp.equals("ok")) {
                    lblResultado.setForeground(Color.BLUE);
                    lblResultado.setText("Registrado. Promedio: " + prom);
                } else {
                    lblResultado.setForeground(Color.RED);
                    lblResultado.setText(resp);
                }

            } else {
                lblResultado.setForeground(Color.RED);
                lblResultado.setText("Notas inválidas (0-5)");
            }

        } catch(NumberFormatException ex) {
            lblResultado.setForeground(Color.RED);
            lblResultado.setText("Error: Ingrese solo números");
        }
    }
}