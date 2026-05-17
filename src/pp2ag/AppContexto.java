package pp2ag;

import pp2ag.model.GestorJugadores;

/**
 * Contexto global simple para el curso (sin inyección de dependencias).
 */
public final class AppContexto {

    public static final GestorJugadores JUGADORES = new GestorJugadores();

    private AppContexto() {
    }
}
