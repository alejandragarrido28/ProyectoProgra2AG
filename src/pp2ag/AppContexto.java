package pp2ag;

import pp2ag.model.AlmacenamientoDatos;
import pp2ag.model.GestorJugadores;

/**
 * Contexto global: acceso a almacenamiento mediante interfaz.
 */
public final class AppContexto {

    public static final AlmacenamientoDatos DATOS = new GestorJugadores();

    /** Alias para compatibilidad con código que use JUGADORES. */
    public static final AlmacenamientoDatos JUGADORES = DATOS;

    private AppContexto() {
    }
}
