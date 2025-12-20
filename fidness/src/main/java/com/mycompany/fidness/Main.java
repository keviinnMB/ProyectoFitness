
/**
 *
 * @author kevin
 */

package com.mycompany.fidness;

import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        // Iniciar GUI en el EDT
        SwingUtilities.invokeLater(() -> {
            VentanaLogin v = new VentanaLogin();
            v.setVisible(true);
        });
    }
}

