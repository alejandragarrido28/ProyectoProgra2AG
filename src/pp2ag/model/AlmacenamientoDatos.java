package pp2ag.model;

import java.util.List;

/**
 * Contrato para almacenar jugadores, logs y partidas (requisito: interfaz de persistencia).
 */
public interface AlmacenamientoDatos {

    Jugador buscarPorUsuario(String usuario);

    boolean existeUsuario(String usuario);

    void registrar(Jugador jugador) throws CredencialesInvalidasException;

    Jugador autenticar(String usuario, String password) throws CredencialesInvalidasException;

    void eliminar(Jugador jugador);

    List<Jugador> listarActivosExcepto(Jugador excluido);

    List<Jugador> listarActivosParaRanking();

    int getCantidad();

    /** Guarda resultado (+3 puntos al ganador), log en ambos jugadores y registro de partida. */
    void registrarResultadoPartida(Jugador ganador, Jugador perdedor, String mensajeLog);

    List<String> obtenerLogsJugador(String usuario);

    List<RegistroPartida> listarPartidasJugador(String usuario);
}
