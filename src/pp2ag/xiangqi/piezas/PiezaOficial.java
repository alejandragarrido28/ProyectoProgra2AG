package pp2ag.xiangqi.piezas;

import pp2ag.xiangqi.Bando;
import pp2ag.xiangqi.Tablero;
import pp2ag.xiangqi.TipoPieza;

public class PiezaOficial extends Pieza {

    public PiezaOficial(Bando bando) {
        super(bando, TipoPieza.OFICIAL);
    }

    @Override
    public boolean movimientoLegal(int fr, int fc, int tr, int tc, Tablero tablero) {
        if (!tablero.dentroPalacio(tr, tc, bando)) {
            return false;
        }
        int df = Math.abs(tr - fr);
        int dc = Math.abs(tc - fc);
        return df == 1 && dc == 1;
    }
}
