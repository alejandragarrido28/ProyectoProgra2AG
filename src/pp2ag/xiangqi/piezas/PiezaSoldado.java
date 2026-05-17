package pp2ag.xiangqi.piezas;

import pp2ag.xiangqi.Bando;
import pp2ag.xiangqi.Tablero;
import pp2ag.xiangqi.TipoPieza;

public class PiezaSoldado extends Pieza {

    public PiezaSoldado(Bando bando) {
        super(bando, TipoPieza.SOLDADO);
    }

    @Override
    public boolean movimientoLegal(int fr, int fc, int tr, int tc, Tablero tablero) {
        int df = tr - fr;
        int dc = tc - fc;
        if (bando == Bando.BLANCO) {
            if (df < 0) {
                return false;
            }
            if (fr < 5) {
                return df == 1 && dc == 0;
            }
            if (df == 1 && dc == 0) {
                return true;
            }
            return df == 0 && Math.abs(dc) == 1;
        } else {
            if (df > 0) {
                return false;
            }
            if (fr > 4) {
                return df == -1 && dc == 0;
            }
            if (df == -1 && dc == 0) {
                return true;
            }
            return df == 0 && Math.abs(dc) == 1;
        }
    }
}
