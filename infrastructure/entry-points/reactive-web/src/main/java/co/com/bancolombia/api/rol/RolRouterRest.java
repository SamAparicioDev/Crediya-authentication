package co.com.bancolombia.api.rol;

import co.com.bancolombia.api.auth.AuthHandler;
import co.com.bancolombia.usecase.usuario.RolUseCase;
import lombok.RequiredArgsConstructor;
import org.springdoc.core.annotations.RouterOperation;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.server.RouterFunction;
import org.springframework.web.reactive.function.server.ServerResponse;

import static org.springframework.web.reactive.function.server.RequestPredicates.POST;
import static org.springframework.web.reactive.function.server.RouterFunctions.route;

@Configuration
@RequiredArgsConstructor
public class RolRouterRest {

    @Bean
    public RouterFunction<ServerResponse> rolRoutes(RolHandler handler) {
        return route(POST("api/rol"), handler::guardarRol);
    }
}
