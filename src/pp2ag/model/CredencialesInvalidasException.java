package pp2ag.model;

/**
 * Error de autenticación o validación de credenciales.
 */
public class CredencialesInvalidasException extends Exception {

    public CredencialesInvalidasException(String message) {
        super(message);
    }
}
