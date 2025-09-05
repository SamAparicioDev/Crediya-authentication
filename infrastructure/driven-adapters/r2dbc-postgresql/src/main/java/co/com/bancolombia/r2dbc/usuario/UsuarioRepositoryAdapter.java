package co.com.bancolombia.r2dbc.usuario;

import co.com.bancolombia.model.usuario.Usuario;
import co.com.bancolombia.model.usuario.gateways.UsuarioRepository;
import co.com.bancolombia.r2dbc.helper.ReactiveAdapterOperations;
import org.reactivecommons.utils.ObjectMapper;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Repository
public class UsuarioRepositoryAdapter extends ReactiveAdapterOperations<Usuario,UsuarioEntity, Long, UsuarioEntityRepository
> implements UsuarioRepository {
    private final UsuarioEntityRepository usuarioEntityRepository;
    private final BCryptPasswordEncoder bCryptPasswordEncoder;

    public UsuarioRepositoryAdapter(UsuarioEntityRepository repository, ObjectMapper mapper, UsuarioEntityRepository usuarioEntityRepository) {
        super(repository, mapper, d -> mapper.map(d, Usuario.class/* change for domain model */));
        this.usuarioEntityRepository = usuarioEntityRepository;
        this.bCryptPasswordEncoder = new BCryptPasswordEncoder();
    }

    @Override
    public Flux<Usuario> findAllUsers() {
        return usuarioEntityRepository.findAll()
                .map((u) -> mapper.map(u, Usuario.class));
    }

    @Override
    public Mono<Usuario> saveUser(Usuario user) {
        user.setPassword(bCryptPasswordEncoder.encode(user.getPassword()));
        return usuarioEntityRepository.save(UsuarioMapper.toUsuarioEntity(user))
                .map(UsuarioMapper::toUsuario);
    }

    @Override
    public Mono<Boolean> existsByEmail(String email) {
        return usuarioEntityRepository.existsByEmail(email);
    }

    @Override
    public Mono<Usuario> findByDocumento(Long documento) {
        return usuarioEntityRepository.findByDocumentoIdentidad(documento)
                .map(UsuarioMapper::toUsuario);
    }


    public Mono<Usuario> findByEmail(String email) {
        return usuarioEntityRepository.findByEmail(email)
                .map((u)-> mapper.map(u, Usuario.class));
    }
}
