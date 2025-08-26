package co.com.bancolombia.usecase.usuario.exceptions;

public class CampoMalformadoException extends RuntimeException {
    public CampoMalformadoException(String message) {
        super(message);
    }
}
