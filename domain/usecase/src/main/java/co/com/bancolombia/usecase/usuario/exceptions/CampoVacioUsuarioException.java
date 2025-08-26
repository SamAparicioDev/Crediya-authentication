package co.com.bancolombia.usecase.usuario.exceptions;

public class CampoVacioUsuarioException extends RuntimeException {
    public CampoVacioUsuarioException(String message) {
        super(message);
    }
}
