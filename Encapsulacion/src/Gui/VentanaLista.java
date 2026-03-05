package Gui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import Clases.ModeloDatos;
import Entidades.Estudiante;

public class VentanaLista extends JFrame {

    public VentanaLista(ModeloDatos modelo) {

        setTitle("Lista de Estudiantes");
        setSize(600,300);
        setLocationRelativeTo(null);

        String[] columnas = {"Nombre","Materia","Nota1","Nota2","Nota3","Promedio"};

        DefaultTableModel modeloTabla = new DefaultTableModel(columnas,0);
        JTable tabla = new JTable(modeloTabla);

        for(Estudiante est : modelo.getEstudiantes().values()) {

            Object[] fila = {
                est.getNombre(),
                est.getMateria(),
                est.getNota1(),
                est.getNota2(),
                est.getNota3(),
                est.getPromedio()
            };

            modeloTabla.addRow(fila);
        }

        add(new JScrollPane(tabla));
    }
}
