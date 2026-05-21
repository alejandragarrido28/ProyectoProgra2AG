package pp2ag.ui;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.format.DateTimeFormatter;
import java.util.List;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.WindowConstants;
import javax.swing.border.EmptyBorder;
import pp2ag.AppContexto;
import pp2ag.model.CredencialesInvalidasException;
import pp2ag.model.AlmacenamientoDatos;
import pp2ag.model.Jugador;
import pp2ag.model.ValidadorRegistro;
import pp2ag.util.OrdenadorRanking;

/**
 * Menú principal tras autenticación.
 */
public class VentanaMenuPrincipal extends JFrame {

    private final AlmacenamientoDatos almacen = AppContexto.DATOS;
    private final Jugador sesion;

    public VentanaMenuPrincipal(Jugador sesion) {
        super("Menú principal");
        this.sesion = sesion;
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setSize(480, 400);
        TemaApp.aplicarVentana(this);
        TemaApp.centrarEnPantalla(this);

        JPanel root = TemaApp.panelContenido();
        root.setLayout(new BorderLayout(0, 12));

        JPanel enc = TemaApp.encabezadoVentana("Menú principal", "Sesión: " + sesion.getUsuario());
        root.add(enc, BorderLayout.NORTH);

        JPanel tarjeta = TemaApp.panelTarjeta();
        tarjeta.setLayout(new GridLayout(4, 1, 0, 8));
        JButton bJugar = TemaApp.botonMenu("Jugar Xiangqi");
        JButton bCuenta = TemaApp.botonMenu("Mi cuenta");
        JButton bReportes = TemaApp.botonMenu("Reportes");
        JButton bLogout = TemaApp.botonMenu("Cerrar sesión");
        tarjeta.add(bJugar);
        tarjeta.add(bCuenta);
        tarjeta.add(bReportes);
        tarjeta.add(bLogout);
        root.add(tarjeta, BorderLayout.CENTER);

        bJugar.addActionListener(this::onJugar);
        bCuenta.addActionListener(this::onCuenta);
        bReportes.addActionListener(this::onReportes);
        bLogout.addActionListener(this::onLogout);

        add(root);
    }

    private void onJugar(ActionEvent e) {
        List<Jugador> rivales = almacen.listarActivosExcepto(sesion);
        if (rivales.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "No hay otros jugadores registrados. No se puede iniciar la partida.",
                    "Sin oponentes", JOptionPane.WARNING_MESSAGE);
            return;
        }
        Jugador[] opciones = rivales.toArray(Jugador[]::new);
        Jugador rival = (Jugador) JOptionPane.showInputDialog(this,
                "Selecciona oponente:",
                "Nueva partida",
                JOptionPane.QUESTION_MESSAGE,
                null,
                opciones,
                opciones[0]);
        if (rival == null) {
            return;
        }
        VentanaJuego juego = new VentanaJuego(sesion, rival, this);
        juego.setVisible(true);
        setVisible(false);
    }

    private void onCuenta(ActionEvent e) {
        mostrarMiCuenta();
    }

    private void onReportes(ActionEvent e) {
        JDialog d = new JDialog(this, "Reportes", true);
        TemaApp.aplicarDialogo(d);
        JPanel root = TemaApp.panelContenido();
        root.setLayout(new BorderLayout(0, 12));
        root.add(TemaApp.encabezadoVentana("Reportes", null), BorderLayout.NORTH);
        JPanel tarjeta = TemaApp.panelTarjeta();
        tarjeta.setLayout(new GridLayout(2, 1, 0, 8));
        JButton bRank = TemaApp.botonMenu("Ranking de jugadores");
        JButton bLog = TemaApp.botonMenu("Mis últimos partidos");
        tarjeta.add(bRank);
        tarjeta.add(bLog);
        root.add(tarjeta, BorderLayout.CENTER);
        d.setContentPane(root);
        bRank.addActionListener(ev -> mostrarRanking());
        bLog.addActionListener(ev -> mostrarYDescargarLogs(d));
        d.pack();
        d.setLocationRelativeTo(this);
        d.setVisible(true);
    }

    private void mostrarRanking() {
        List<Jugador> lista = almacen.listarActivosParaRanking();
        Jugador[] arr = lista.toArray(Jugador[]::new);
        new OrdenadorRanking().ordenarPorPuntosDesc(arr, arr.length);
        StringBuilder sb = new StringBuilder();
        sb.append("POSICIÓN — USUARIO — PUNTOS\n\n");
        int pos = 1;
        for (Jugador j : arr) {
            sb.append(String.format("%2d", pos++)).append("  —  ")
                    .append(j.getUsuario()).append("  —  ").append(j.getPuntos()).append('\n');
        }
        JTextArea ta = new JTextArea(sb.toString(), 16, 36);
        TemaApp.estilizarArea(ta);
        JOptionPane.showMessageDialog(this, TemaApp.scrollNeutro(ta), "Ranking", JOptionPane.INFORMATION_MESSAGE);
    }

    private void mostrarYDescargarLogs(JDialog parent) {
        StringBuilder sb = new StringBuilder();
        for (String linea : almacen.obtenerLogsJugador(sesion.getUsuario())) {
            sb.append(linea).append(System.lineSeparator());
        }
        if (sb.length() == 0) {
            sb.append("Aún no hay partidas registradas.");
        }
        JTextArea ta = new JTextArea(sb.toString(), 18, 44);
        TemaApp.estilizarArea(ta);
        JPanel panel = TemaApp.panelContenido();
        panel.setLayout(new BorderLayout(0, 12));
        panel.add(TemaApp.encabezadoVentana("Mis últimos juegos", null), BorderLayout.NORTH);
        panel.add(TemaApp.scrollNeutro(ta), BorderLayout.CENTER);
        JButton guardar = TemaApp.botonAccion("Descargar archivo");
        JPanel sur = new JPanel(new BorderLayout());
        sur.setOpaque(false);
        sur.add(guardar, BorderLayout.EAST);
        panel.add(sur, BorderLayout.SOUTH);

        JDialog d2 = new JDialog(parent, "Historial", true);
        TemaApp.aplicarDialogo(d2);
        d2.setContentPane(panel);
        d2.pack();
        d2.setLocationRelativeTo(parent);
        guardar.addActionListener(ev -> {
            JFileChooser fc = new JFileChooser();
            if (fc.showSaveDialog(d2) == JFileChooser.APPROVE_OPTION) {
                Path path = fc.getSelectedFile().toPath();
                try {
                    Files.write(path, sb.toString().getBytes(StandardCharsets.UTF_8));
                    JOptionPane.showMessageDialog(d2, "Archivo guardado correctamente.");
                } catch (IOException ex) {
                    JOptionPane.showMessageDialog(d2, "No se pudo guardar: " + ex.getMessage(),
                            "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
        d2.setVisible(true);
    }

    private void mostrarMiCuenta() {
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        JDialog d = new JDialog(this, "Mi cuenta", true);
        TemaApp.aplicarDialogo(d);

        JPanel root = TemaApp.panelContenido();
        root.setLayout(new BorderLayout(0, 12));
        root.add(TemaApp.encabezadoVentana("Mi cuenta", sesion.getUsuario()), BorderLayout.NORTH);

        JPanel info = TemaApp.panelTarjeta();
        info.setLayout(new GridLayout(4, 1, 0, 6));
        info.add(filaInfo("Usuario", sesion.getUsuario()));
        info.add(filaInfo("Puntos", String.valueOf(sesion.getPuntos())));
        info.add(filaInfo("Fecha de ingreso", sesion.getFechaIngreso().format(fmt)));
        info.add(filaInfo("Activo", sesion.isActivo() ? "Sí" : "No"));
        root.add(info, BorderLayout.CENTER);

        JPanel sur = new JPanel(new GridLayout(2, 1, 0, 8));
        sur.setOpaque(false);
        JButton cambiar = TemaApp.botonMenu("Cambiar contraseña");
        JButton eliminar = TemaApp.botonAccion("Eliminar cuenta");
        sur.add(cambiar);
        sur.add(eliminar);
        root.add(sur, BorderLayout.SOUTH);

        d.setContentPane(root);
        cambiar.addActionListener(ev -> dialogoCambiarPassword(d));
        eliminar.addActionListener(ev -> dialogoEliminarCuenta(d));
        d.pack();
        d.setLocationRelativeTo(this);
        d.setVisible(true);
    }

    private JPanel filaInfo(String etiqueta, String valor) {
        JPanel p = new JPanel(new BorderLayout());
        p.setOpaque(false);
        p.add(TemaApp.etiquetaSubtitulo(etiqueta + ":"), BorderLayout.WEST);
        JLabel v = new JLabel(valor);
        v.setFont(TemaApp.FUENTE_SUBTITULO);
        v.setForeground(TemaApp.TEXTO);
        p.add(v, BorderLayout.EAST);
        return p;
    }

    private void dialogoCambiarPassword(JDialog perfil) {
        JPanel form = new JPanel(new GridLayout(3, 2, 10, 10));
        form.setBackground(TemaApp.FONDO);
        form.setBorder(new EmptyBorder(8, 8, 8, 8));
        JPasswordField actual = new JPasswordField();
        JPasswordField nueva = new JPasswordField();
        JPasswordField nueva2 = new JPasswordField();
        TemaApp.estilizarCampo(actual);
        TemaApp.estilizarCampo(nueva);
        TemaApp.estilizarCampo(nueva2);
        form.add(TemaApp.etiquetaSubtitulo("Contraseña actual"));
        form.add(actual);
        form.add(TemaApp.etiquetaSubtitulo("Nueva (5 alfanum.)"));
        form.add(nueva);
        form.add(TemaApp.etiquetaSubtitulo("Repetir nueva"));
        form.add(nueva2);
        int ok = JOptionPane.showConfirmDialog(perfil, form, "Cambiar contraseña", JOptionPane.OK_CANCEL_OPTION);
        if (ok != JOptionPane.OK_OPTION) {
            return;
        }
        if (!sesion.getPassword().equals(new String(actual.getPassword()))) {
            JOptionPane.showMessageDialog(perfil, "Contraseña actual incorrecta.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        String n1 = new String(nueva.getPassword());
        String n2 = new String(nueva2.getPassword());
        if (!n1.equals(n2)) {
            JOptionPane.showMessageDialog(perfil, "Las nuevas contraseñas no coinciden.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        try {
            ValidadorRegistro.validarPasswordNueva(n1);
            sesion.setPassword(n1);
            JOptionPane.showMessageDialog(perfil, "Contraseña actualizada.");
            perfil.dispose();
        } catch (CredencialesInvalidasException ex) {
            JOptionPane.showMessageDialog(perfil, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void dialogoEliminarCuenta(JDialog perfil) {
        int conf = JOptionPane.showConfirmDialog(perfil,
                "¿Seguro que deseas eliminar tu cuenta? Esta acción no se puede deshacer.",
                "Confirmar",
                JOptionPane.YES_NO_OPTION);
        if (conf != JOptionPane.YES_OPTION) {
            return;
        }
        JPasswordField pass = new JPasswordField();
        TemaApp.estilizarCampo(pass);
        int ok = JOptionPane.showConfirmDialog(perfil, pass, "Introduce tu contraseña", JOptionPane.OK_CANCEL_OPTION);
        if (ok != JOptionPane.OK_OPTION) {
            return;
        }
        if (!sesion.getPassword().equals(new String(pass.getPassword()))) {
            JOptionPane.showMessageDialog(perfil, "Contraseña incorrecta.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        sesion.setActivo(false);
        almacen.eliminar(sesion);
        JOptionPane.showMessageDialog(perfil, "Cuenta eliminada.");
        perfil.dispose();
        dispose();
        VentanaInicio.mostrar();
    }

    private void onLogout(ActionEvent e) {
        dispose();
        VentanaInicio.mostrar();
    }

    public void reabrir() {
        setVisible(true);
    }
}
