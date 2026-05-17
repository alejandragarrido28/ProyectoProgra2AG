package pp2ag.model;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

/**
 * Almacén de jugadores basado en arreglo extensible (copia a nuevo arreglo al crecer).
 */
public class GestorJugadores {

    private static final int CAPACIDAD_INICIAL = 16;
    private Jugador[] jugadores = new Jugador[CAPACIDAD_INICIAL];
    private int cantidad = 0;

    public synchronized Jugador buscarPorUsuario(String usuario) {
        Objects.requireNonNull(usuario, "usuario");
        for (int i = 0; i < cantidad; i++) {
            if (jugadores[i].getUsuario().equalsIgnoreCase(usuario)) {
                return jugadores[i];
            }
        }
        return null;
    }

    public synchronized boolean existeUsuario(String usuario) {
        return buscarPorUsuario(usuario) != null;
    }

    public synchronized void registrar(Jugador j) throws CredencialesInvalidasException {
        if (existeUsuario(j.getUsuario())) {
            throw new CredencialesInvalidasException("El nombre de usuario ya existe.");
        }
        if (cantidad >= jugadores.length) {
            jugadores = Arrays.copyOf(jugadores, jugadores.length * 2);
        }
        jugadores[cantidad++] = j;
    }

    public synchronized Jugador autenticar(String usuario, String password) throws CredencialesInvalidasException {
        Jugador j = buscarPorUsuario(usuario);
        if (j == null || !j.isActivo()) {
            throw new CredencialesInvalidasException("Usuario o contraseña incorrectos.");
        }
        if (!j.getPassword().equals(password)) {
            throw new CredencialesInvalidasException("Usuario o contraseña incorrectos.");
        }
        return j;
    }

    public synchronized void eliminar(Jugador j) {
        for (int i = 0; i < cantidad; i++) {
            if (jugadores[i] == j) {
                System.arraycopy(jugadores, i + 1, jugadores, i, cantidad - i - 1);
                jugadores[--cantidad] = null;
                return;
            }
        }
    }

    /**
     * Jugadores activos distintos del indicado (para elegir oponente).
     */
    public synchronized List<Jugador> listarActivosExcepto(Jugador excluido) {
        List<Jugador> out = new ArrayList<>();
        for (int i = 0; i < cantidad; i++) {
            Jugador j = jugadores[i];
            if (j.isActivo() && (excluido == null || !j.getUsuario().equalsIgnoreCase(excluido.getUsuario()))) {
                out.add(j);
            }
        }
        return out;
    }

    /**
     * Todos los jugadores activos para ranking.
     */
    public synchronized List<Jugador> listarActivosParaRanking() {
        List<Jugador> out = new ArrayList<>();
        for (int i = 0; i < cantidad; i++) {
            if (jugadores[i].isActivo()) {
                out.add(jugadores[i]);
            }
        }
        return out;
    }

    public synchronized int getCantidad() {
        return cantidad;
    }
}
