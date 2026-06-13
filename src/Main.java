
import ui.VentanaPrincipal;

import javax.swing.*;

/**
 * Punto de entrada de GymNutritionApp.
 * Lanza la ventana principal con tema oscuro moderno FlatLaf.
 *
 * @author Consu
 * @version 1.0
 */
public class Main {

    public static void main(String[] args) {
        try {
            for (UIManager.LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        SwingUtilities.invokeLater(() -> {
            new VentanaPrincipal().setVisible(true);
        });
    }
}