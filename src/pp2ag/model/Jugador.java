package pp2ag.model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Representa un jugador registrado en el sistema.
 */
public class Jugador {

    private final String usuario;
    private String password;
    private int puntos;
    private final LocalDateTime fechaIngreso;
    private boolean activo;
    private final List<String> logUltimosJuegos;

    public Jugador(String usuario, String password) {
        this.usuario = usuario;
        this.password = password;
        this.puntos = 0;
        this.fechaIngreso = LocalDateTime.now();
        this.activo = true;
        this.logUltimosJuegos = new ArrayList<>();
    }

    public String getUsuario() {
        return usuario;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public int getPuntos() {
        return puntos;
    }

    public void setPuntos(int puntos) {
        this.puntos = puntos;
    }

    public void sumarPuntos(int delta) {
        this.puntos += delta;
    }

    public LocalDateTime getFechaIngreso() {
        return fechaIngreso;
    }

    public boolean isActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }

    public List<String> getLogUltimosJuegos() {
        return Collections.unmodifiableList(logUltimosJuegos);
    }

    public void registrarEnLog(String linea) {
        logUltimosJuegos.add(0, linea);
    }
}
