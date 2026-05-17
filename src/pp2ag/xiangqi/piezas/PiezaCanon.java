package pp2ag.xiangqi.piezas;

import pp2ag.xiangqi.Bando;
import pp2ag.xiangqi.Tablero;
import pp2ag.xiangqi.TipoPieza;

public class PiezaCanon extends Pieza {

    public PiezaCanon(Bando bando) {
        super(bando, TipoPieza.CANON);
    }

    @Override
    public boolean movimientoLegal(int fr, int fc, int tr, int tc, Tablero tablero) {
        if (fr != tr && fc != tc) {
            return false;
        }
        Pieza destino = tablero.casilla(tr, tc);
        int obstaculos = tablero.cuentaObstaculosEnLineaRec(fr, fc, tr, tc);
        if (destino == null) {
            return obstaculos == 0;
        }
        if (!esEnemigo(destino)) {
            return false;
        }
        return obstaculos == 1;
    }
}
