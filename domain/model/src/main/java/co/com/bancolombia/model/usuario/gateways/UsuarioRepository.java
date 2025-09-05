package co.com.bancolombia.model.usuario.gateways;

import co.com.bancolombia.model.usuario.Usuario;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface UsuarioRepository {
     Flux<Usuario> findAllUsers();
     Mono<Usuario> saveUser(Usuario user);
     Mono<Boolean> existsByEmail(String email);
     Mono<Usuario> findByDocumento(Long documento);
     Mono<Usuario> findByEmail(String email);
}
