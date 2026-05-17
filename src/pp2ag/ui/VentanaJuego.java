package pp2ag.ui;

import java.awt.BorderLayout;
import java.awt.event.ActionEvent;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.WindowConstants;
import javax.swing.border.EmptyBorder;
import pp2ag.model.Jugador;
import pp2ag.xiangqi.Bando;
import pp2ag.xiangqi.PartidaXiangqi;

/**
 * Ventana de partida con opción de retirada confirmada.
 */
public class VentanaJuego extends JFrame {

    private final PartidaXiangqi partida;
    private final VentanaMenuPrincipal menu;
    private final JLabel lblEstado;
    private final PanelTablero panel;

    public VentanaJuego(Jugador jugadorBlancoAbajo, Jugador jugadorAzulArriba, VentanaMenuPrincipal menu) {
        super("Partida — Xiangqi");
        this.menu = menu;
        this.partida = new PartidaXiangqi(jugadorBlancoAbajo, jugadorAzulArriba);
        setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        setSize(700, 800);
        TemaApp.aplicarVentana(this);
        TemaApp.centrarEnPantalla(this);

        JPanel root = TemaApp.panelContenido();
        root.setLayout(new BorderLayout(0, 12));

        JPanel barra = TemaApp.panelTarjeta();
        barra.setLayout(new BorderLayout(12, 0));
        barra.setBorder(new EmptyBorder(12, 14, 12, 14));

        lblEstado = TemaApp.etiquetaSubtitulo(textoTurno());
        lblEstado.setFont(TemaApp.FUENTE_BOTON);
        lblEstado.setForeground(TemaApp.TEXTO);

        JPanel jugadores = new JPanel();
        jugadores.setOpaque(false);
        jugadores.setLayout(new javax.swing.BoxLayout(jugadores, javax.swing.BoxLayout.Y_AXIS));
        jugadores.add(TemaApp.etiquetaSubtitulo(
                "Rojo (abajo): " + jugadorBlancoAbajo.getUsuario()
                + "  ·  Negro (arriba): " + jugadorAzulArriba.getUsuario()));

        JPanel izq = new JPanel(new BorderLayout());
        izq.setOpaque(false);
        izq.add(jugadores, BorderLayout.NORTH);
        izq.add(lblEstado, BorderLayout.SOUTH);

        JButton retirar = TemaApp.botonAccion("Retirar");
        retirar.addActionListener(this::onRetirar);

        barra.add(izq, BorderLayout.CENTER);
        barra.add(retirar, BorderLayout.EAST);
        root.add(barra, BorderLayout.NORTH);

        JPanel marcoTablero = TemaApp.panelTarjeta();
        marcoTablero.setLayout(new BorderLayout());
        panel = new PanelTablero(partida, this::actualizarEstado);
        marcoTablero.add(panel, BorderLayout.CENTER);
        root.add(marcoTablero, BorderLayout.CENTER);

        add(root);

        addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosed(java.awt.event.WindowEvent e) {
                if (menu != null) {
                    menu.reabrir();
                }
            }
        });
    }

    private String textoTurno() {
        if (partida.isTerminada()) {
            return "Partida finalizada.";
        }
        String lado = partida.getTurno() == Bando.BLANCO ? "rojo (abajo)" : "negro (arriba)";
        return "Turno de " + partida.jugadorActual().getUsuario() + " — " + lado;
    }

    private void actualizarEstado() {
        lblEstado.setText(textoTurno());
        panel.repaint();
        if (partida.isTerminada()) {
            finalizarPorCapturaRey();
        }
    }

    private void finalizarPorCapturaRey() {
        Jugador ganador = partida.getTurno() == Bando.BLANCO
                ? partida.getJugadorBlanco()
                : partida.getJugadorAzul();
        Jugador perdedor = partida.getTurno() == Bando.BLANCO
                ? partida.getJugadorAzul()
                : partida.getJugadorBlanco();
        String log = "JUGADOR " + ganador.getUsuario().toUpperCase() + " VENCIO A JUGADOR "
                + perdedor.getUsuario().toUpperCase() + ", FELICIDADES HAS GANADO 3 PUNTOS";
        ganador.sumarPuntos(3);
        ganador.registrarEnLog(log);
        perdedor.registrarEnLog(log);
        JOptionPane.showMessageDialog(this, log, "Fin de partida", JOptionPane.INFORMATION_MESSAGE);
        dispose();
    }

    private void onRetirar(ActionEvent e) {
        if (partida.isTerminada()) {
            return;
        }
        int r = JOptionPane.showConfirmDialog(this,
                "¿Confirmas que deseas retirarte? Perderás la partida.",
                "Retirada",
                JOptionPane.YES_NO_OPTION);
        if (r != JOptionPane.YES_OPTION) {
            return;
        }
        Bando quien = partida.getTurno();
        Jugador retirado = partida.jugadorActual();
        Jugador ganador = quien == Bando.BLANCO ? partida.getJugadorAzul() : partida.getJugadorBlanco();
        String log = "JUGADOR " + retirado.getUsuario().toUpperCase() + " SE HA RETIRADO, FELICITACIONES JUGADOR "
                + ganador.getUsuario().toUpperCase() + ", HAS GANADO 3 PUNTOS";
        ganador.sumarPuntos(3);
        ganador.registrarEnLog(log);
        retirado.registrarEnLog(log);
        partida.setTerminada(true);
        JOptionPane.showMessageDialog(this, log, "Fin de partida", JOptionPane.INFORMATION_MESSAGE);
        dispose();
    }
}
