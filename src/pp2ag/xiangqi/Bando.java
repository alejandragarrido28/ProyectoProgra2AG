package pp2ag.xiangqi;

/**
 * Bando inferior (blanco) mueve primero; superior (azul) es el oponente.
 */
public enum Bando {
    BLANCO,
    AZUL;

    public Bando opuesto() {
        return this == BLANCO ? AZUL : BLANCO;
    }
}
