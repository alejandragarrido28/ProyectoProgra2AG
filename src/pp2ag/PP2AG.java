/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package pp2ag;

import javax.swing.SwingUtilities;
import pp2ag.ui.TemaApp;
import pp2ag.ui.VentanaInicio;

public class PP2AG {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            TemaApp.instalarGlobal();
            VentanaInicio.mostrar();
        });
    }
}
