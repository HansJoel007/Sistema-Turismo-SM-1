package com.sistematurismo;

import com.sistematurismo.vista.Menu;

public class Main {

    public static void main(String[] args) {
        // Opcional: dejar el mismo look and feel Nimbus
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info :
                    javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (Exception ex) {
            // ignoramos, si falla se queda con el look and feel por defecto
        }

        // Lanzar la ventana principal
        java.awt.EventQueue.invokeLater(() -> {
            new Menu().setVisible(true);
        });
    }
}
