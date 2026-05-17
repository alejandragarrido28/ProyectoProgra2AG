package pp2ag.xiangqi.piezas;

import pp2ag.xiangqi.Bando;
import pp2ag.xiangqi.Tablero;
import pp2ag.xiangqi.TipoPieza;

public class PiezaElefante extends Pieza {

    public PiezaElefante(Bando bando) {
        super(bando, TipoPieza.ELEFANTE);
    }

    @Override
    public boolean movimientoLegal(int fr, int fc, int tr, int tc, Tablero tablero) {
        if (!tablero.mitadPropia(tr, bando)) {
            return false;
        }
        int df = tr - fr;
        int dc = tc - fc;
        if (Math.abs(df) != 2 || Math.abs(dc) != 2) {
            return false;
        }
        int mr = fr + df / 2;
        int mc = fc + dc / 2;
        return tablero.casilla(mr, mc) == null;
    }
}
