package pp2ag.ui;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.LinearGradientPaint;
import java.awt.RenderingHints;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.geom.Point2D;
import javax.swing.JPanel;
import pp2ag.xiangqi.Bando;
import pp2ag.xiangqi.PartidaXiangqi;
import pp2ag.xiangqi.Tablero;
import pp2ag.xiangqi.piezas.Pieza;

/**
 * Tablero Xiangqi tradicional: discos crema con ideogramas (rojo abajo, negro arriba).
 */
public class PanelTablero extends JPanel {

    private static final int MARCO = 20;
    private static final int MARGEN = 24;
    private static final int RADIO_FICHA = 21;

    private static final Color FICHA_FONDO = new Color(255, 250, 238);
    private static final Color FICHA_ROJO = new Color(178, 32, 32);
    private static final Color FICHA_NEGRO = new Color(28, 28, 30);

    private static final Font FUENTE_RIO = crearFuenteChina(15);
    private static final Font FUENTE_FICHA = crearFuenteChina(22);

    private final PartidaXiangqi partida;
    private final Runnable onCambio;
    private int selF = -1;
    private int selC = -1;

    private static Font crearFuenteChina(int tam) {
        String[] familias = {"Microsoft YaHei", "SimSun", "KaiTi", "Serif"};
        for (String f : familias) {
            Font font = new Font(f, Font.BOLD, tam);
            if (font.canDisplay('帥') && font.canDisplay('將')) {
                return font;
            }
        }
        return new Font(Font.SANS_SERIF, Font.BOLD, tam);
    }

    public PanelTablero(PartidaXiangqi partida, Runnable onCambio) {
        this.partida = partida;
        this.onCambio = onCambio;
        setOpaque(false);
        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (partida.isTerminada()) {
                    return;
                }
                int[] cel = pixelACelda(e.getX(), e.getY());
                if (cel == null) {
                    return;
                }
                int f = cel[0];
                int c = cel[1];
                Tablero t = partida.getTablero();
                Pieza p = t.casilla(f, c);
                if (p != null && p.getBando() == partida.getTurno()) {
                    selF = f;
                    selC = c;
                    repaint();
                    return;
                }
                if (selF >= 0 && partida.intentarMover(selF, selC, f, c)) {
                    selF = -1;
                    selC = -1;
                    onCambio.run();
                }
                repaint();
            }
        });
    }

    private int gridX0() {
        return MARCO + MARGEN;
    }

    private int gridY0() {
        return MARCO + MARGEN;
    }

    private int gridAncho() {
        return getWidth() - 2 * (MARCO + MARGEN);
    }

    private int gridAlto() {
        return getHeight() - 2 * (MARCO + MARGEN);
    }

    private int celdaAPixelFila(int filaTablero) {
        int alto = gridAlto();
        int filaPantalla = Tablero.FILAS - 1 - filaTablero;
        return gridY0() + filaPantalla * alto / (Tablero.FILAS - 1);
    }

    private int celdaAPixelCol(int col) {
        return gridX0() + col * gridAncho() / (Tablero.COLS - 1);
    }

    private int[] pixelACelda(int x, int y) {
        int ancho = gridAncho();
        int alto = gridAlto();
        if (ancho <= 0 || alto <= 0) {
            return null;
        }
        int col = Math.round((float) (x - gridX0()) * (Tablero.COLS - 1) / ancho);
        int filaPant = Math.round((float) (y - gridY0()) * (Tablero.FILAS - 1) / alto);
        if (col < 0 || col >= Tablero.COLS || filaPant < 0 || filaPant >= Tablero.FILAS) {
            return null;
        }
        return new int[]{Tablero.FILAS - 1 - filaPant, col};
    }

    private int yRioSuperior() {
        int y4 = celdaAPixelFila(4);
        int y5 = celdaAPixelFila(5);
        return (y4 + y5) / 2 - 10;
    }

    private int yRioInferior() {
        int y4 = celdaAPixelFila(4);
        int y5 = celdaAPixelFila(5);
        return (y4 + y5) / 2 + 10;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

        int w = getWidth();
        int h = getHeight();

        g2.setColor(TemaApp.TABLERO_MARCO_EXT);
        g2.fillRect(0, 0, w, h);
        g2.setColor(TemaApp.TABLERO_MARCO_INT);
        g2.fillRect(6, 6, w - 12, h - 12);

        int gx = gridX0();
        int gy = gridY0();
        int ancho = gridAncho();
        int alto = gridAlto();

        LinearGradientPaint madera = new LinearGradientPaint(
                new Point2D.Float(gx, gy),
                new Point2D.Float(gx + ancho, gy + alto),
                new float[]{0f, 0.5f, 1f},
                new Color[]{TemaApp.TABLERO_MADERA_CLARA, TemaApp.TABLERO_MADERA_OSCURA, TemaApp.TABLERO_MADERA_CLARA});
        g2.setPaint(madera);
        g2.fillRect(gx - 4, gy - 4, ancho + 8, alto + 8);

        g2.setColor(new Color(255, 200, 80, 25));
        g2.setStroke(new BasicStroke(1f));
        for (int i = 0; i < 14; i++) {
            int y = gy + i * alto / 13;
            g2.drawLine(gx, y, gx + ancho, y);
        }

        int yRioArriba = yRioSuperior();
        int yRioAbajo = yRioInferior();
        g2.setColor(TemaApp.TABLERO_RIO);
        g2.fillRect(gx, yRioArriba, ancho, yRioAbajo - yRioArriba);

        dibujarLineas(g2, gx, gy, ancho, alto, yRioArriba, yRioAbajo);
        dibujarTextoRio(g2, gx, ancho, yRioArriba, yRioAbajo);
        dibujarPalacio(g2, gx, gy, ancho, alto, 0, 2);
        dibujarPalacio(g2, gx, gy, ancho, alto, 7, 9);

        Tablero t = partida.getTablero();
        for (int f = 0; f < Tablero.FILAS; f++) {
            for (int c = 0; c < Tablero.COLS; c++) {
                Pieza p = t.casilla(f, c);
                if (p != null) {
                    dibujarPieza(g2, p, f, c);
                }
            }
        }
    }

    private void dibujarLineas(Graphics2D g2, int gx, int gy, int ancho, int alto,
            int yRioArriba, int yRioAbajo) {
        g2.setColor(TemaApp.TABLERO_LINEA);
        g2.setStroke(new BasicStroke(1.5f));
        for (int r = 0; r < Tablero.FILAS; r++) {
            int y = gy + r * alto / (Tablero.FILAS - 1);
            g2.drawLine(gx, y, gx + ancho, y);
        }
        for (int c = 0; c < Tablero.COLS; c++) {
            int x = gx + c * ancho / (Tablero.COLS - 1);
            g2.drawLine(x, gy, x, yRioArriba);
            g2.drawLine(x, yRioAbajo, x, gy + alto);
        }
    }

    private void dibujarTextoRio(Graphics2D g2, int gx, int ancho, int yRioArriba, int yRioAbajo) {
        g2.setFont(FUENTE_RIO);
        g2.setColor(TemaApp.TABLERO_RIO_TEXTO);
        int cy = (yRioArriba + yRioAbajo) / 2;
        FontMetrics fm = g2.getFontMetrics();
        String izq = "楚 河";
        String der = "漢 界";
        int yTexto = cy + fm.getAscent() / 2 - 2;
        g2.drawString(izq, gx + ancho / 4 - fm.stringWidth(izq) / 2, yTexto);
        g2.drawString(der, gx + 3 * ancho / 4 - fm.stringWidth(der) / 2, yTexto);
    }

    private void dibujarPalacio(Graphics2D g2, int gx, int gy, int ancho, int alto, int fMin, int fMax) {
        g2.setColor(TemaApp.TABLERO_PALACIO);
        g2.setStroke(new BasicStroke(1.3f));
        int c0 = 3;
        int c1 = 5;
        int x0 = gx + c0 * ancho / (Tablero.COLS - 1);
        int x1 = gx + c1 * ancho / (Tablero.COLS - 1);
        int y0 = gy + (Tablero.FILAS - 1 - fMax) * alto / (Tablero.FILAS - 1);
        int y1 = gy + (Tablero.FILAS - 1 - fMin) * alto / (Tablero.FILAS - 1);
        g2.drawLine(x0, y0, x1, y1);
        g2.drawLine(x1, y0, x0, y1);
    }

    private void dibujarPieza(Graphics2D g2, Pieza p, int f, int c) {
        int cx = celdaAPixelCol(c);
        int cy = celdaAPixelFila(f);
        boolean sel = f == selF && c == selC;
        boolean rojo = p.getBando() == Bando.BLANCO;
        Color colorBando = rojo ? FICHA_ROJO : FICHA_NEGRO;

        if (sel) {
            g2.setColor(TemaApp.SELECCION_FICHA);
            g2.setStroke(new BasicStroke(3.5f));
            g2.drawOval(cx - RADIO_FICHA - 5, cy - RADIO_FICHA - 5,
                    (RADIO_FICHA + 5) * 2, (RADIO_FICHA + 5) * 2);
        }

        g2.setColor(FICHA_FONDO);
        g2.fillOval(cx - RADIO_FICHA, cy - RADIO_FICHA, RADIO_FICHA * 2, RADIO_FICHA * 2);

        g2.setColor(colorBando);
        g2.setStroke(new BasicStroke(3f));
        g2.drawOval(cx - RADIO_FICHA, cy - RADIO_FICHA, RADIO_FICHA * 2, RADIO_FICHA * 2);

        g2.setStroke(new BasicStroke(1f));
        g2.drawOval(cx - RADIO_FICHA + 4, cy - RADIO_FICHA + 4,
                (RADIO_FICHA - 4) * 2, (RADIO_FICHA - 4) * 2);

        g2.setColor(colorBando);
        g2.setFont(FUENTE_FICHA);
        String simbolo = p.etiquetaChina();
        FontMetrics fm = g2.getFontMetrics();
        g2.drawString(simbolo, cx - fm.stringWidth(simbolo) / 2, cy + fm.getAscent() / 2 - 3);
    }

    @Override
    public Dimension getPreferredSize() {
        return new Dimension(580, 640);
    }
}
