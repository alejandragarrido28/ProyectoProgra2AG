package pp2ag.ui;

import java.awt.Color;
import java.awt.Font;
import java.awt.Window;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.JPasswordField;
import javax.swing.UIManager;
import javax.swing.border.EmptyBorder;

/**
 * Tema cálido amarillo–naranja para toda la aplicación.
 */
public final class TemaApp {

    /* Fondos y superficies */
    public static final Color FONDO = new Color(255, 248, 230);
    public static final Color PANEL = new Color(255, 239, 210);
    public static final Color PANEL_ALT = new Color(255, 228, 181);
    public static final Color BORDE = new Color(230, 168, 72);
    public static final Color BORDE_SUAVE = new Color(245, 200, 120);

    /* Texto */
    public static final Color TEXTO = new Color(92, 52, 18);
    public static final Color TEXTO_SECUNDARIO = new Color(140, 88, 32);
    public static final Color TITULO_ACENTO = new Color(198, 98, 24);

    /* Botones */
    public static final Color BOTON = new Color(255, 224, 150);
    public static final Color BOTON_HOVER = new Color(255, 200, 100);
    public static final Color BOTON_ACENTO = new Color(230, 126, 34);
    public static final Color BOTON_ACENTO_HOVER = new Color(243, 156, 18);
    public static final Color BOTON_ACENTO_TEXTO = new Color(255, 252, 245);

    /* Tablero */
    public static final Color TABLERO_MARCO_EXT = new Color(166, 78, 28);
    public static final Color TABLERO_MARCO_INT = new Color(198, 108, 42);
    public static final Color TABLERO_MADERA_CLARA = new Color(248, 210, 120);
    public static final Color TABLERO_MADERA_OSCURA = new Color(232, 178, 72);
    public static final Color TABLERO_LINEA = new Color(120, 68, 24);
    public static final Color TABLERO_RIO = new Color(255, 245, 200);
    public static final Color TABLERO_RIO_TEXTO = new Color(180, 110, 40);
    public static final Color TABLERO_PALACIO = new Color(160, 95, 35);
    public static final Color SELECCION_FICHA = new Color(255, 152, 0);

    public static final Font FUENTE_TITULO = new Font("Segoe UI", Font.BOLD, 22);
    public static final Font FUENTE_SUBTITULO = new Font("Segoe UI", Font.PLAIN, 13);
    public static final Font FUENTE_BOTON = new Font("Segoe UI", Font.PLAIN, 14);

    private static final int MARGEN = 20;
    private static final int ESPACIO = 12;

    private TemaApp() {
    }

    public static void instalarGlobal() {
        UIManager.put("Panel.background", PANEL);
        UIManager.put("OptionPane.background", FONDO);
        UIManager.put("TextField.background", Color.WHITE);
        UIManager.put("PasswordField.background", Color.WHITE);
        UIManager.put("TextArea.background", new Color(255, 252, 245));
        UIManager.put("ScrollPane.background", PANEL);
        UIManager.put("Viewport.background", new Color(255, 252, 245));
    }

    public static JPanel panelContenido() {
        JPanel p = new JPanel();
        p.setBackground(FONDO);
        p.setBorder(new EmptyBorder(MARGEN, MARGEN, MARGEN, MARGEN));
        return p;
    }

    public static JPanel panelTarjeta() {
        JPanel p = new JPanel();
        p.setBackground(PANEL);
        p.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDE, 2),
                new EmptyBorder(ESPACIO, ESPACIO, ESPACIO, ESPACIO)));
        return p;
    }

    public static JLabel etiquetaTitulo(String texto) {
        JLabel l = new JLabel(texto);
        l.setFont(FUENTE_TITULO);
        l.setForeground(TITULO_ACENTO);
        return l;
    }

    public static JLabel etiquetaSubtitulo(String texto) {
        JLabel l = new JLabel(texto);
        l.setFont(FUENTE_SUBTITULO);
        l.setForeground(TEXTO_SECUNDARIO);
        return l;
    }

    public static JButton botonMenu(String texto) {
        JButton b = new JButton(texto);
        b.setFont(FUENTE_BOTON);
        b.setBackground(BOTON);
        b.setForeground(TEXTO);
        b.setFocusPainted(false);
        b.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDE_SUAVE),
                new EmptyBorder(12, 16, 12, 16)));
        b.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseEntered(java.awt.event.MouseEvent e) {
                b.setBackground(BOTON_HOVER);
            }

            @Override
            public void mouseExited(java.awt.event.MouseEvent e) {
                b.setBackground(BOTON);
            }
        });
        return b;
    }

    public static JButton botonAccion(String texto) {
        JButton b = new JButton(texto);
        b.setFont(FUENTE_BOTON);
        b.setBackground(BOTON_ACENTO);
        b.setForeground(BOTON_ACENTO_TEXTO);
        b.setFocusPainted(false);
        b.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(180, 90, 20)),
                new EmptyBorder(10, 14, 10, 14)));
        b.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseEntered(java.awt.event.MouseEvent e) {
                b.setBackground(BOTON_ACENTO_HOVER);
            }

            @Override
            public void mouseExited(java.awt.event.MouseEvent e) {
                b.setBackground(BOTON_ACENTO);
            }
        });
        return b;
    }

    public static void estilizarCampo(JComponent campo) {
        campo.setFont(FUENTE_SUBTITULO);
        campo.setBackground(new Color(255, 252, 245));
        campo.setForeground(TEXTO);
        if (campo instanceof JTextField || campo instanceof JPasswordField) {
            campo.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(BORDE_SUAVE),
                    new EmptyBorder(6, 8, 6, 8)));
        }
    }

    public static void estilizarArea(JTextArea area) {
        area.setFont(new Font("Consolas", Font.PLAIN, 13));
        area.setForeground(TEXTO);
        area.setBackground(new Color(255, 252, 245));
        area.setBorder(new EmptyBorder(8, 8, 8, 8));
    }

    public static JScrollPane scrollNeutro(java.awt.Component view) {
        JScrollPane sp = new JScrollPane(view);
        sp.setBorder(BorderFactory.createLineBorder(BORDE_SUAVE));
        sp.getViewport().setBackground(new Color(255, 252, 245));
        sp.setBackground(PANEL);
        return sp;
    }

    public static void aplicarVentana(JFrame frame) {
        frame.getContentPane().setBackground(FONDO);
        frame.setFont(FUENTE_SUBTITULO);
    }

    public static void aplicarDialogo(JDialog dialog) {
        dialog.getContentPane().setBackground(FONDO);
    }

    public static JPanel encabezadoVentana(String titulo, String subtitulo) {
        JPanel h = new JPanel();
        h.setLayout(new javax.swing.BoxLayout(h, javax.swing.BoxLayout.Y_AXIS));
        h.setOpaque(false);
        h.setBorder(new EmptyBorder(0, 0, 16, 0));
        h.add(etiquetaTitulo(titulo));
        if (subtitulo != null && !subtitulo.trim().isEmpty()) {
            h.add(javax.swing.Box.createVerticalStrut(4));
            h.add(etiquetaSubtitulo(subtitulo));
        }
        return h;
    }

    public static void centrarEnPantalla(Window w) {
        w.setLocationRelativeTo(null);
    }
}
