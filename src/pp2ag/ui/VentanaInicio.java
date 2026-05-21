package pp2ag.ui;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import javax.swing.WindowConstants;
import javax.swing.border.EmptyBorder;
import pp2ag.AppContexto;
import pp2ag.model.CredencialesInvalidasException;
import pp2ag.model.AlmacenamientoDatos;
import pp2ag.model.Jugador;
import pp2ag.model.ValidadorRegistro;

/**
 * Menú inicial: iniciar sesión, crear jugador o salir.
 */
public class VentanaInicio extends JFrame {

    private final AlmacenamientoDatos almacen = AppContexto.DATOS;

    public VentanaInicio() {
        super("Xiangqi");
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setSize(440, 340);
        TemaApp.aplicarVentana(this);
        TemaApp.centrarEnPantalla(this);

        JPanel root = TemaApp.panelContenido();
        root.setLayout(new BorderLayout(0, 12));

        JPanel enc = TemaApp.encabezadoVentana("Xiangqi", "Inicio de sesión");
        root.add(enc, BorderLayout.NORTH);

        JPanel tarjeta = TemaApp.panelTarjeta();
        tarjeta.setLayout(new BorderLayout(0, 12));
        tarjeta.add(TemaApp.etiquetaSubtitulo("Elige una opción para continuar"), BorderLayout.NORTH);

        JPanel botones = new JPanel(new GridLayout(3, 1, 0, 8));
        botones.setOpaque(false);
        JButton bLogin = TemaApp.botonMenu("Iniciar sesión");
        JButton bCrear = TemaApp.botonMenu("Crear jugador");
        JButton bSalir = TemaApp.botonMenu("Salir");
        botones.add(bLogin);
        botones.add(bCrear);
        botones.add(bSalir);
        tarjeta.add(botones, BorderLayout.CENTER);
        root.add(tarjeta, BorderLayout.CENTER);

        bLogin.addActionListener(this::onLogin);
        bCrear.addActionListener(this::onCrear);
        bSalir.addActionListener(e -> System.exit(0));

        add(root);
    }

    private void onLogin(ActionEvent e) {
        JPanel form = new JPanel(new GridLayout(2, 2, 10, 10));
        form.setBackground(TemaApp.FONDO);
        form.setBorder(new EmptyBorder(8, 8, 8, 8));
        JTextField usuario = new JTextField();
        JPasswordField pass = new JPasswordField();
        TemaApp.estilizarCampo(usuario);
        TemaApp.estilizarCampo(pass);
        form.add(TemaApp.etiquetaSubtitulo("Usuario"));
        form.add(usuario);
        form.add(TemaApp.etiquetaSubtitulo("Contraseña"));
        form.add(pass);
        int ok = JOptionPane.showConfirmDialog(this, form, "Iniciar sesión", JOptionPane.OK_CANCEL_OPTION);
        if (ok != JOptionPane.OK_OPTION) {
            return;
        }
        try {
            Jugador j = almacen.autenticar(usuario.getText().trim(), new String(pass.getPassword()));
            abrirMenuPrincipal(j);
        } catch (CredencialesInvalidasException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void onCrear(ActionEvent e) {
        JPanel form = new JPanel(new GridLayout(2, 2, 10, 10));
        form.setBackground(TemaApp.FONDO);
        form.setBorder(new EmptyBorder(8, 8, 8, 8));
        JTextField usuario = new JTextField();
        JPasswordField pass = new JPasswordField();
        TemaApp.estilizarCampo(usuario);
        TemaApp.estilizarCampo(pass);
        form.add(TemaApp.etiquetaSubtitulo("Usuario"));
        form.add(usuario);
        form.add(TemaApp.etiquetaSubtitulo("Contraseña (5 alfanum.)"));
        form.add(pass);
        int ok = JOptionPane.showConfirmDialog(this, form, "Crear jugador", JOptionPane.OK_CANCEL_OPTION);
        if (ok != JOptionPane.OK_OPTION) {
            return;
        }
        try {
            ValidadorRegistro.validarUsuario(usuario.getText().trim());
            ValidadorRegistro.validarPasswordNueva(new String(pass.getPassword()));
            Jugador j = new Jugador(usuario.getText().trim(), new String(pass.getPassword()));
            almacen.registrar(j);
            JOptionPane.showMessageDialog(this, "Registro exitoso. Entrando al menú principal.");
            abrirMenuPrincipal(j);
        } catch (CredencialesInvalidasException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void abrirMenuPrincipal(Jugador j) {
        dispose();
        VentanaMenuPrincipal mp = new VentanaMenuPrincipal(j);
        mp.setVisible(true);
    }

    public static void mostrar() {
        SwingUtilities.invokeLater(() -> new VentanaInicio().setVisible(true));
    }
}
