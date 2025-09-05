package co.com.bancolombia.api.usuario;

import co.com.bancolombia.model.usuario.Usuario;
import co.com.bancolombia.usecase.usuario.UsuarioUseCase;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;

@Component
@RequiredArgsConstructor
@Log4j2
public class UsuarioHandler {
    private final UsuarioUseCase usuarioUseCase;



    public Mono<ServerResponse> listarUsuarios(ServerRequest serverRequest) {
        return ServerResponse.ok().contentType(MediaType.APPLICATION_JSON)
                .body(usuarioUseCase.listarUsuarios(), Usuario.class);
    }

    public Mono<ServerResponse> registrarUsuario(ServerRequest request) {
        return request.bodyToMono(UsuarioDTO.class)
                .map(UsuarioMapper::toUsuario)
                .flatMap(usuarioUseCase::guardarUsuario)
                .flatMap(u -> {
                    return ServerResponse.ok()
                            .contentType(MediaType.APPLICATION_JSON)
                            .bodyValue(UsuarioMapper.toUsuarioResponse(u));
                })
                .doOnError(e -> log.error("Error al registrar usuario: {}", e.getMessage(), e));
    }

    public Mono<ServerResponse> obtenerUsuarioPorNumeroDocumento(ServerRequest request) {
        Long numeroDocumento = Long.valueOf(request.pathVariable("numeroDocumento"));
        return usuarioUseCase.obtenerUsuarioPorDocumento(numeroDocumento)
                .flatMap(usuario -> {
                    return ServerResponse.ok()
                            .contentType(MediaType.APPLICATION_JSON)
                            .bodyValue(UsuarioMapper.toUsuarioResponse(usuario));
                })
                .switchIfEmpty(ServerResponse.notFound().build())
                .doOnError(e -> log.error("Error al obtener usuario por número de documento: {}", e.getMessage(), e));
    }

}