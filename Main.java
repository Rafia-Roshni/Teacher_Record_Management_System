package main;

import javax.swing.SwingUtilities;
import ui.TeacherManagementGUI;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            TeacherManagementGUI gui = new TeacherManagementGUI();
            gui.setVisible(true);
        });
    }
}
