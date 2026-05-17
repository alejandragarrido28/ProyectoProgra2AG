package pp2ag.xiangqi;

import pp2ag.model.Jugador;
import pp2ag.xiangqi.piezas.Pieza;
import pp2ag.xiangqi.piezas.PiezaRey;

/**
 * Estado de una partida en curso entre dos jugadores humanos.
 */
public class PartidaXiangqi {

    private final Jugador jugadorBlanco;
    private final Jugador jugadorAzul;
    private final Tablero tablero = new Tablero();
    private Bando turno = Bando.BLANCO;
    private boolean terminada;

    public PartidaXiangqi(Jugador jugadorBlanco, Jugador jugadorAzul) {
        this.jugadorBlanco = jugadorBlanco;
        this.jugadorAzul = jugadorAzul;
        this.tablero.inicializar();
    }

    public Tablero getTablero() {
        return tablero;
    }

    public Bando getTurno() {
        return turno;
    }

    public Jugador getJugadorBlanco() {
        return jugadorBlanco;
    }

    public Jugador getJugadorAzul() {
        return jugadorAzul;
    }

    public boolean isTerminada() {
        return terminada;
    }

    public void setTerminada(boolean terminada) {
        this.terminada = terminada;
    }

    public Jugador jugadorActual() {
        return turno == Bando.BLANCO ? jugadorBlanco : jugadorAzul;
    }

    public boolean intentarMover(int fr, int fc, int tr, int tc) {
        if (terminada) {
            return false;
        }
        if (!tablero.movimientoLegalTotal(fr, fc, tr, tc, turno)) {
            return false;
        }
        Pieza destino = tablero.casilla(tr, tc);
        tablero.aplicarMovimiento(fr, fc, tr, tc);
        if (destino instanceof PiezaRey) {
            terminada = true;
        } else {
            turno = turno.opuesto();
        }
        return true;
    }

}
