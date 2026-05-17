package pp2ag.model;

import java.util.regex.Pattern;

/**
 * Validaciones de registro según el enunciado.
 */
public final class ValidadorRegistro {

    private static final Pattern PASSWORD = Pattern.compile("^[A-Za-z0-9]{5}$");

    private ValidadorRegistro() {
    }

    public static final void validarUsuario(String usuario) throws CredencialesInvalidasException {
        if (usuario == null || usuario.trim().isEmpty()) {
            throw new CredencialesInvalidasException("El usuario no puede estar vacío.");
        }
        if (usuario.contains(" ")) {
            throw new CredencialesInvalidasException("El usuario no debe contener espacios.");
        }
    }

    public static final void validarPasswordNueva(String password) throws CredencialesInvalidasException {
        if (password == null || !PASSWORD.matcher(password).matches()) {
            throw new CredencialesInvalidasException("La contraseña debe tener exactamente 5 caracteres alfanuméricos.");
        }
    }
}
