package co.com.bancolombia.r2dbc.usuario;

import co.com.bancolombia.model.usuario.Usuario;
import co.com.bancolombia.model.usuario.gateways.UsuarioRepository;
import co.com.bancolombia.r2dbc.helper.ReactiveAdapterOperations;
import org.reactivecommons.utils.ObjectMapper;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Repository
public class UsuarioRepositoryAdapter extends ReactiveAdapterOperations<Usuario,UsuarioEntity, Long, UsuarioEntityRepository
> implements UsuarioRepository {
    private final UsuarioEntityRepository usuarioEntityRepository;

    public UsuarioRepositoryAdapter(UsuarioEntityRepository repository, ObjectMapper mapper, UsuarioEntityRepository usuarioEntityRepository) {
        super(repository, mapper, d -> mapper.map(d, Usuario.class/* change for domain model */));
        this.usuarioEntityRepository = usuarioEntityRepository;
    }

    @Override
    public Flux<Usuario> findAllUsers() {
        return usuarioEntityRepository.findAll()
                .map((u) -> mapper.map(u, Usuario.class));
    }

    @Override
    @Transactional
    public Mono<Usuario> saveUser(Usuario user) {
        UsuarioEntity entity = mapper.map(user, UsuarioEntity.class);
        return usuarioEntityRepository.save(entity)
                .map(saved -> mapper.map(saved, Usuario.class));
    }

    @Override
    public Mono<Boolean> existsByEmail(String email) {
        return usuarioEntityRepository.existsByEmail(email);
    }
}
