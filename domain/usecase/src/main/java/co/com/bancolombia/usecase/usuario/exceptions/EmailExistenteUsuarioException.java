package co.com.bancolombia.usecase.usuario.exceptions;

public class EmailExistenteUsuarioException extends RuntimeException {
    public EmailExistenteUsuarioException(String message) {
        super(message);
    }
}
