package pp2ag.ui;

import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.net.URL;
import java.util.EnumMap;
import java.util.Map;
import javax.imageio.ImageIO;
import pp2ag.xiangqi.Bando;
import pp2ag.xiangqi.TipoPieza;

/**
 * Fichas desde imágenes PNG en {@code pp2ag/resources/iconos}.
 */
public final class IconosPieza {

    private static final String RUTA = "/pp2ag/resources/iconos/";
    private static final Map<TipoPieza, BufferedImage> ROJO = new EnumMap<>(TipoPieza.class);
    private static final Map<TipoPieza, BufferedImage> NEGRO = new EnumMap<>(TipoPieza.class);

    static {
        cargar(TipoPieza.REY, "rey.png");
        cargar(TipoPieza.OFICIAL, "oficial.png");
        cargar(TipoPieza.ELEFANTE, "elefante.png");
        cargar(TipoPieza.CABALLO, "caballo.png");
        cargar(TipoPieza.CARRO, "carro.png");
        cargar(TipoPieza.CANON, "canon.png");
        cargar(TipoPieza.SOLDADO, "soldado.png");
    }

    private IconosPieza() {
    }

    private static void cargar(TipoPieza tipo, String archivo) {
        try {
            URL url = IconosPieza.class.getResource(RUTA + archivo);
            if (url == null) {
                return;
            }
            BufferedImage img = ImageIO.read(url);
            ROJO.put(tipo, img);
            NEGRO.put(tipo, aNegro(img));
        } catch (IOException ignored) {
        }
    }

    private static BufferedImage aNegro(BufferedImage src) {
        int w = src.getWidth();
        int h = src.getHeight();
        BufferedImage out = new BufferedImage(w, h, BufferedImage.TYPE_INT_ARGB);
        for (int y = 0; y < h; y++) {
            for (int x = 0; x < w; x++) {
                int argb = src.getRGB(x, y);
                int a = (argb >> 24) & 0xFF;
                int r = (argb >> 16) & 0xFF;
                int g = (argb >> 8) & 0xFF;
                int b = argb & 0xFF;
                if (a < 30) {
                    out.setRGB(x, y, argb);
                } else if (r > 100 && r > g + 15) {
                    out.setRGB(x, y, (a << 24) | (55 << 16) | (42 << 8) | 28);
                } else {
                    out.setRGB(x, y, argb);
                }
            }
        }
        return out;
    }

    public static boolean hayImagenes() {
        return ROJO.size() == 7;
    }

    public static void dibujar(Graphics2D g2, TipoPieza tipo, Bando bando, int cx, int cy, int tam) {
        Map<TipoPieza, BufferedImage> mapa = bando == Bando.BLANCO ? ROJO : NEGRO;
        BufferedImage img = mapa.get(tipo);
        if (img == null) {
            return;
        }
        g2.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
        g2.drawImage(img, cx - tam / 2, cy - tam / 2, tam, tam, null);
    }
}
