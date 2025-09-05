package co.com.bancolombia.r2dbc.usuario;


import co.com.bancolombia.model.usuario.Usuario;
import org.springframework.data.repository.query.ReactiveQueryByExampleExecutor;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Mono;


public interface UsuarioEntityRepository extends ReactiveCrudRepository<UsuarioEntity, Long>, ReactiveQueryByExampleExecutor<UsuarioEntity> {
    Mono<Boolean> existsByEmail(String email);
    Mono<UsuarioEntity> findByDocumentoIdentidad(Long documentoIdentidad);
    Mono<UsuarioEntity> findByEmail(String email);
}
