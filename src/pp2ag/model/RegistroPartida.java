package pp2ag.model;

import java.time.LocalDateTime;

/**
 * Registro de una partida finalizada en el almacenamiento.
 */
public class RegistroPartida {

    private final LocalDateTime fecha;
    private final String usuarioGanador;
    private final String usuarioPerdedor;
    private final String mensaje;

    public RegistroPartida(String usuarioGanador, String usuarioPerdedor, String mensaje) {
        this.fecha = LocalDateTime.now();
        this.usuarioGanador = usuarioGanador;
        this.usuarioPerdedor = usuarioPerdedor;
        this.mensaje = mensaje;
    }

    public LocalDateTime getFecha() {
        return fecha;
    }

    public String getUsuarioGanador() {
        return usuarioGanador;
    }

    public String getUsuarioPerdedor() {
        return usuarioPerdedor;
    }

    public String getMensaje() {
        return mensaje;
    }
}
