package Gui;

import javax.swing.*;

public class AcercaDeDialog extends JDialog {

    public AcercaDeDialog(JFrame parent) {

        super(parent, "Acerca de miguel angel armero m", true);

        setSize(300,200);
        setLocationRelativeTo(parent);

        JLabel lbl = new JLabel(
            "<html>Sistema Control de Notas<br>" +
            "Versión 1.0<br>" +
            "Desarrollado en Java Swing</html>",
            SwingConstants.CENTER
        );

        add(lbl);
    }
}