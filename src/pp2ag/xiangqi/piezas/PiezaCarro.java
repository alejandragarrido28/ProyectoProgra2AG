package pp2ag.xiangqi.piezas;

import pp2ag.xiangqi.Bando;
import pp2ag.xiangqi.Tablero;
import pp2ag.xiangqi.TipoPieza;

public class PiezaCarro extends Pieza {

    public PiezaCarro(Bando bando) {
        super(bando, TipoPieza.CARRO);
    }

    @Override
    public boolean movimientoLegal(int fr, int fc, int tr, int tc, Tablero tablero) {
        if (fr != tr && fc != tc) {
            return false;
        }
        return tablero.cuentaObstaculosEnLineaRec(fr, fc, tr, tc) == 0;
    }
}
