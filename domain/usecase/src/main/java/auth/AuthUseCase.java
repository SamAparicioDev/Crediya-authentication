package auth;

import co.com.bancolombia.model.auth.Auth;
import co.com.bancolombia.model.auth.gateways.AuthRepository;
import co.com.bancolombia.model.rol.gateways.RolRepository;
import co.com.bancolombia.model.usuario.gateways.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

import java.util.logging.Logger;

@RequiredArgsConstructor
public class AuthUseCase {
    private final AuthRepository authRepository;
    private final UsuarioRepository usuarioRepository;
    private final RolRepository rolRepository;
    private final Logger log4j;

    public Mono<String> login(Auth auth) {
        return usuarioRepository.findByEmail(auth.getEmail())
                .switchIfEmpty(Mono.error(new RuntimeException("Usuario no encontrado")))
                .flatMap(usuario -> authRepository.login(auth));
    }
}
