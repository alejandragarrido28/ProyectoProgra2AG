/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package pp2ag;

import javax.swing.SwingUtilities;
import pp2ag.ui.ManejadorExcepcionesGlobal;
import pp2ag.ui.TemaApp;
import pp2ag.ui.VentanaInicio;

/**
 * Solo arranque de la aplicación; sin lógica de juego ni de datos.
 */
public class PP2AG {

    public static void main(String[] args) {
        ManejadorExcepcionesGlobal.instalar();
        SwingUtilities.invokeLater(() -> {
            try {
                TemaApp.instalarGlobal();
                VentanaInicio.mostrar();
            } catch (Exception ex) {
                javax.swing.JOptionPane.showMessageDialog(null,
                        "No se pudo iniciar la aplicación: " + ex.getMessage(),
                        "Error", javax.swing.JOptionPane.ERROR_MESSAGE);
            }
        });
    }
}
