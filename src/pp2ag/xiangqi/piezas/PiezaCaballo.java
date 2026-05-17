package pp2ag.xiangqi.piezas;

import pp2ag.xiangqi.Bando;
import pp2ag.xiangqi.Tablero;
import pp2ag.xiangqi.TipoPieza;

public class PiezaCaballo extends Pieza {

    public PiezaCaballo(Bando bando) {
        super(bando, TipoPieza.CABALLO);
    }

    @Override
    public boolean movimientoLegal(int fr, int fc, int tr, int tc, Tablero tablero) {
        int df = tr - fr;
        int dc = tc - fc;
        if (Math.abs(df) == 2 && Math.abs(dc) == 1) {
            int piernaF = fr + Integer.signum(df);
            return tablero.casilla(piernaF, fc) == null;
        }
        if (Math.abs(df) == 1 && Math.abs(dc) == 2) {
            int piernaC = fc + Integer.signum(dc);
            return tablero.casilla(fr, piernaC) == null;
        }
        return false;
    }
}
