package pp2ag.xiangqi.piezas;

import pp2ag.xiangqi.Bando;
import pp2ag.xiangqi.Tablero;
import pp2ag.xiangqi.TipoPieza;

/**
 * Pieza abstracta del tablero; cada subtipo implementa las reglas de movimiento.
 */
public abstract class Pieza {

    protected final Bando bando;
    protected final TipoPieza tipo;

    protected Pieza(Bando bando, TipoPieza tipo) {
        this.bando = bando;
        this.tipo = tipo;
    }

    public Bando getBando() {
        return bando;
    }

    public TipoPieza getTipo() {
        return tipo;
    }

    /**
     * Carácter chino tradicional según tipo y bando (rojo abajo, negro arriba).
     */
    public final String etiquetaChina() {
        boolean rojo = bando == Bando.BLANCO;
        switch (tipo) {
            case REY:
                return rojo ? "帥" : "將";
            case OFICIAL:
                return rojo ? "仕" : "士";
            case ELEFANTE:
                return rojo ? "相" : "象";
            case CABALLO:
                return rojo ? "傌" : "馬";
            case CARRO:
                return rojo ? "俥" : "車";
            case CANON:
                return rojo ? "炮" : "砲";
            case SOLDADO:
                return rojo ? "兵" : "卒";
            default:
                return "?";
        }
    }

    /**
     * Valida movimiento desde (fr,fc) hacia (tr,tc) asumiendo que esta pieza está en el origen.
     */
    public abstract boolean movimientoLegal(int fr, int fc, int tr, int tc, Tablero tablero);

    public boolean esEnemigo(Pieza otra) {
        return otra != null && otra.bando != this.bando;
    }
}
