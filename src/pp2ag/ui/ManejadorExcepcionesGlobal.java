package pp2ag.ui;

import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;

/**
 * Evita que excepciones no capturadas cierren la aplicación sin aviso.
 */
public final class ManejadorExcepcionesGlobal {

    private ManejadorExcepcionesGlobal() {
    }

    public static void instalar() {
        Thread.setDefaultUncaughtExceptionHandler((hilo, ex) -> mostrarError(ex));
        System.setProperty("sun.awt.exception.handler", ManejadorAwt.class.getName());
    }

    private static void mostrarError(Throwable ex) {
        ex.printStackTrace();
        Runnable aviso = () -> JOptionPane.showMessageDialog(null,
                "Ocurrió un error inesperado:\n" + ex.getMessage(),
                "Error",
                JOptionPane.ERROR_MESSAGE);
        if (SwingUtilities.isEventDispatchThread()) {
            aviso.run();
        } else {
            SwingUtilities.invokeLater(aviso);
        }
    }

    /** Handler para excepciones del hilo de eventos AWT/Swing. */
    public static final class ManejadorAwt {

        public ManejadorAwt() {
        }

        public void handle(Throwable ex) {
            mostrarError(ex);
        }
    }
}
