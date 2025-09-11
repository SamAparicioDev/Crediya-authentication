package co.com.bancolombia.api.rol;

import co.com.bancolombia.model.rol.Rol;
import co.com.bancolombia.usecase.usuario.RolUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;

@RequiredArgsConstructor
@Component
public class RolHandler {

    private final RolUseCase rolUseCase;

    Mono<ServerResponse> guardarRol(ServerRequest request) {
        return request.bodyToMono(Rol.class)
                .flatMap(rolUseCase::guardarRol)
                .flatMap(rol -> ServerResponse.ok()
                        .bodyValue(rol)
                );
    }
}
