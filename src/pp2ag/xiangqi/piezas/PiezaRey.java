package pp2ag.xiangqi.piezas;

import pp2ag.xiangqi.Bando;
import pp2ag.xiangqi.Tablero;
import pp2ag.xiangqi.TipoPieza;

public class PiezaRey extends Pieza {

    public PiezaRey(Bando bando) {
        super(bando, TipoPieza.REY);
    }

    @Override
    public boolean movimientoLegal(int fr, int fc, int tr, int tc, Tablero tablero) {
        if (!tablero.dentroPalacio(tr, tc, bando)) {
            return false;
        }
        int df = Math.abs(tr - fr);
        int dc = Math.abs(tc - fc);
        if (df + dc != 1) {
            return false;
        }
        return df == 0 || dc == 0;
    }
}
