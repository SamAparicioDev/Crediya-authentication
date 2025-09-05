package co.com.bancolombia.api.auth;

import co.com.bancolombia.model.auth.Auth;
import auth.AuthUseCase;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;

@Component
@RequiredArgsConstructor
@Log4j2
public class AuthHandler {

    private final AuthUseCase authUseCase;

    public Mono<ServerResponse> login(ServerRequest request) {
        log.info("Hola");
        return request.bodyToMono(Auth.class)
                .flatMap(authUseCase::login)
                .flatMap(token -> ServerResponse.ok()
                        .bodyValue(token)
                )
                .doOnError(e -> log.error("Error during login: {}", e.getMessage(), e));
    }
}
