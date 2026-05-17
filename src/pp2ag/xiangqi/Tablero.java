package pp2ag.xiangqi;

import pp2ag.xiangqi.piezas.Pieza;
import pp2ag.xiangqi.piezas.PiezaCaballo;
import pp2ag.xiangqi.piezas.PiezaCanon;
import pp2ag.xiangqi.piezas.PiezaCarro;
import pp2ag.xiangqi.piezas.PiezaElefante;
import pp2ag.xiangqi.piezas.PiezaOficial;
import pp2ag.xiangqi.piezas.PiezaRey;
import pp2ag.xiangqi.piezas.PiezaSoldado;

/**
 * Tablero 9 columnas × 10 filas. Fila 0 = retaguardia blanca, fila 9 = retaguardia azul.
 */
public class Tablero {

    public static final int FILAS = 10;
    public static final int COLS = 9;

    private final Pieza[][] celdas = new Pieza[FILAS][COLS];

    public Pieza casilla(int fila, int col) {
        return celdas[fila][col];
    }

    public void colocar(int fila, int col, Pieza p) {
        celdas[fila][col] = p;
    }

    public void limpiar(int fila, int col) {
        celdas[fila][col] = null;
    }

    public boolean dentro(int f, int c) {
        return f >= 0 && f < FILAS && c >= 0 && c < COLS;
    }

    public boolean dentroPalacio(int f, int c, Bando b) {
        if (c < 3 || c > 5) {
            return false;
        }
        if (b == Bando.BLANCO) {
            return f >= 0 && f <= 2;
        }
        return f >= 7 && f <= 9;
    }

    /** Mitad del bando (no puede cruzar el río el elefante). */
    public boolean mitadPropia(int fila, Bando b) {
        if (b == Bando.BLANCO) {
            return fila >= 0 && fila <= 4;
        }
        return fila >= 5 && fila <= 9;
    }

    public void inicializar() {
        for (int f = 0; f < FILAS; f++) {
            for (int c = 0; c < COLS; c++) {
                celdas[f][c] = null;
            }
        }
        Bando w = Bando.BLANCO;
        Bando u = Bando.AZUL;
        colocar(0, 0, new PiezaCarro(w));
        colocar(0, 1, new PiezaCaballo(w));
        colocar(0, 2, new PiezaElefante(w));
        colocar(0, 3, new PiezaOficial(w));
        colocar(0, 4, new PiezaRey(w));
        colocar(0, 5, new PiezaOficial(w));
        colocar(0, 6, new PiezaElefante(w));
        colocar(0, 7, new PiezaCaballo(w));
        colocar(0, 8, new PiezaCarro(w));
        colocar(2, 1, new PiezaCanon(w));
        colocar(2, 7, new PiezaCanon(w));
        colocar(3, 0, new PiezaSoldado(w));
        colocar(3, 2, new PiezaSoldado(w));
        colocar(3, 4, new PiezaSoldado(w));
        colocar(3, 6, new PiezaSoldado(w));
        colocar(3, 8, new PiezaSoldado(w));

        colocar(9, 0, new PiezaCarro(u));
        colocar(9, 1, new PiezaCaballo(u));
        colocar(9, 2, new PiezaElefante(u));
        colocar(9, 3, new PiezaOficial(u));
        colocar(9, 4, new PiezaRey(u));
        colocar(9, 5, new PiezaOficial(u));
        colocar(9, 6, new PiezaElefante(u));
        colocar(9, 7, new PiezaCaballo(u));
        colocar(9, 8, new PiezaCarro(u));
        colocar(7, 1, new PiezaCanon(u));
        colocar(7, 7, new PiezaCanon(u));
        colocar(6, 0, new PiezaSoldado(u));
        colocar(6, 2, new PiezaSoldado(u));
        colocar(6, 4, new PiezaSoldado(u));
        colocar(6, 6, new PiezaSoldado(u));
        colocar(6, 8, new PiezaSoldado(u));
    }

    /**
     * Cuenta piezas en el segmento abierto entre dos casillas alineadas ortogonalmente (recursivo).
     */
    public final int cuentaObstaculosEnLineaRec(int fr, int fc, int tr, int tc) {
        if (fr == tr && fc == tc) {
            return 0;
        }
        int sf = Integer.compare(tr, fr);
        int sc = Integer.compare(tc, fc);
        return cuentaObstaculosPasoRec(fr + sf, fc + sc, tr, tc, sf, sc);
    }

    private int cuentaObstaculosPasoRec(int f, int c, int tr, int tc, int sf, int sc) {
        if (f == tr && c == tc) {
            return 0;
        }
        int n = casilla(f, c) == null ? 0 : 1;
        return n + cuentaObstaculosPasoRec(f + sf, c + sc, tr, tc, sf, sc);
    }

    /**
     * Cuenta todas las piezas del tablero (segunda función recursiva del proyecto).
     */
    public final int contarPiezasRec() {
        return contarDesdeCeldaRec(0, 0);
    }

    private int contarDesdeCeldaRec(int f, int c) {
        if (f >= FILAS) {
            return 0;
        }
        if (c >= COLS) {
            return contarDesdeCeldaRec(f + 1, 0);
        }
        int aqui = casilla(f, c) != null ? 1 : 0;
        return aqui + contarDesdeCeldaRec(f, c + 1);
    }

    public boolean generalesEnfrentados() {
        int cBlanco = -1;
        int fBlanco = -1;
        int cAzul = -1;
        int fAzul = -1;
        for (int f = 0; f < FILAS; f++) {
            for (int c = 0; c < COLS; c++) {
                Pieza p = casilla(f, c);
                if (p instanceof PiezaRey) {
                    if (p.getBando() == Bando.BLANCO) {
                        fBlanco = f;
                        cBlanco = c;
                    } else {
                        fAzul = f;
                        cAzul = c;
                    }
                }
            }
        }
        if (cBlanco < 0 || cAzul < 0 || cBlanco != cAzul) {
            return false;
        }
        return columnaLibreEntre(fBlanco, fAzul, cBlanco);
    }

    private boolean columnaLibreEntre(int f1, int f2, int col) {
        int a = Math.min(f1, f2) + 1;
        int b = Math.max(f1, f2) - 1;
        for (int f = a; f <= b; f++) {
            if (casilla(f, col) != null) {
                return false;
            }
        }
        return true;
    }

    public boolean movimientoLegalTotal(int fr, int fc, int tr, int tc, Bando turno) {
        if (!dentro(fr, fc) || !dentro(tr, tc)) {
            return false;
        }
        Pieza pieza = casilla(fr, fc);
        if (pieza == null || pieza.getBando() != turno) {
            return false;
        }
        Pieza destino = casilla(tr, tc);
        if (destino != null && destino.getBando() == turno) {
            return false;
        }
        if (!pieza.movimientoLegal(fr, fc, tr, tc, this)) {
            return false;
        }
        Pieza capturada = destino;
        colocar(tr, tc, pieza);
        limpiar(fr, fc);
        boolean ok = !generalesEnfrentados();
        colocar(fr, fc, pieza);
        colocar(tr, tc, capturada);
        return ok;
    }

    public void aplicarMovimiento(int fr, int fc, int tr, int tc) {
        Pieza p = casilla(fr, fc);
        limpiar(fr, fc);
        colocar(tr, tc, p);
    }
}
