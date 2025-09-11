package co.com.bancolombia.api.usuario;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import org.springdoc.core.annotations.RouterOperation;
import org.springdoc.core.annotations.RouterOperations;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.server.RouterFunction;
import org.springframework.web.reactive.function.server.ServerResponse;

import static org.springframework.web.reactive.function.server.RequestPredicates.GET;
import static org.springframework.web.reactive.function.server.RequestPredicates.POST;
import static org.springframework.web.reactive.function.server.RouterFunctions.route;

@Configuration
public class RouterRest {
    @Bean
    @RouterOperations({
            @RouterOperation(path = "/api/usuario", beanClass = UsuarioHandler.class, beanMethod = "listarUsuarios",
                    operation = @Operation(operationId = "listarUsuarios",
                            summary = "Listar todos los usuarios",
                            responses = @ApiResponse(responseCode = "200", description = "Lista de usuarios")
                    )
            ),
            @RouterOperation(path = "/api/usuario", beanClass = UsuarioHandler.class, beanMethod = "registrarUsuario",
                    operation = @Operation(operationId = "registrarUsuario",
                            summary = "Registrar un usuario",
                            responses = @ApiResponse(responseCode = "200", description = "Usuario registrado")
                    )
            ),
            @RouterOperation(path = "/api/usuario/documento/{numeroDocumento}", beanClass = UsuarioHandler.class, beanMethod = "obtenerUsuarioPorNumeroDocumento",
                    operation = @Operation(operationId = "obtenerUsuarioPorNumeroDocumento",
                            summary = "Obtener usuario por documento",
                            responses = {
                                    @ApiResponse(responseCode = "200", description = "Usuario encontrado"),
                                    @ApiResponse(responseCode = "404", description = "Usuario no encontrado")
                            }
                    )
            )
    })
    public RouterFunction<ServerResponse> usuarioRoutes(UsuarioHandler handler) {
        return route(GET("/api/usuario"), handler::listarUsuarios)
                .andRoute(POST("/api/usuario"), handler::registrarUsuario)
                .andRoute(GET("/api/usuario/documento/{numeroDocumento}"), handler::obtenerUsuarioPorNumeroDocumento);
    }
}
