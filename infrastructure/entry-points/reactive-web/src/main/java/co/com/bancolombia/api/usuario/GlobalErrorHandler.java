package co.com.bancolombia.infrastructure.handler;

import co.com.bancolombia.usecase.usuario.exceptions.CampoMalformadoException;
import co.com.bancolombia.usecase.usuario.exceptions.CampoVacioUsuarioException;
import co.com.bancolombia.usecase.usuario.exceptions.EmailExistenteUsuarioException;
import org.springframework.boot.web.reactive.error.ErrorWebExceptionHandler;
import org.springframework.core.annotation.Order;
import org.springframework.core.io.buffer.DataBuffer;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

import java.nio.charset.StandardCharsets;

@Component
@Order(-2)
public class GlobalErrorHandler implements ErrorWebExceptionHandler {

    @Override
    public Mono<Void> handle(ServerWebExchange exchange, Throwable ex) {
        if (exchange.getResponse().isCommitted()) {
            return Mono.error(ex);
        }

        HttpStatus httpStatus;
        String message = ex.getMessage();

        switch (ex) {
            case CampoVacioUsuarioException campoVacioUsuarioException -> httpStatus = HttpStatus.BAD_REQUEST;
            case EmailExistenteUsuarioException emailExistenteUsuarioException -> httpStatus = HttpStatus.CONFLICT;
            case CampoMalformadoException campoMalformadoException -> httpStatus = HttpStatus.BAD_REQUEST;
            default -> {
                httpStatus = HttpStatus.INTERNAL_SERVER_ERROR;
                message = "Error interno del servidor";
            }
        }

        exchange.getResponse().setStatusCode(httpStatus);
        exchange.getResponse().getHeaders().setContentType(MediaType.TEXT_PLAIN);

        DataBuffer buffer = exchange.getResponse()
                .bufferFactory()
                .wrap(message.getBytes(StandardCharsets.UTF_8));

        return exchange.getResponse().writeWith(Mono.just(buffer));
    }
}
