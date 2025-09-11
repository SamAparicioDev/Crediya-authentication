package co.com.bancolombia.r2dbc.rol;

import co.com.bancolombia.model.rol.Rol;
import co.com.bancolombia.model.rol.gateways.RolRepository;
import co.com.bancolombia.r2dbc.helper.ReactiveAdapterOperations;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Mono;

@Repository
public class RolRepositoryAdapter extends ReactiveAdapterOperations<Rol, RolEntity, Long, RolEntityRepository> implements RolRepository {
    private final RolEntityRepository rolEntityRepository;

    public RolRepositoryAdapter(RolEntityRepository repository, org.reactivecommons.utils.ObjectMapper mapper, RolEntityRepository rolEntityRepository) {
        super(repository, mapper, d -> mapper.map(d, Rol.class));
        this.rolEntityRepository = rolEntityRepository;
    }
    @Override
    public Mono<Rol> findById(Long id){
        return rolEntityRepository.findById(id)
                .map(rolEntity -> mapper.map(rolEntity, Rol.class));
    }

    @Override
    public Mono<Rol> saveRol(Rol rol) {
        return rolEntityRepository.save(mapper.map(rol, RolEntity.class))
                .map(rolEntity -> mapper.map(rolEntity, Rol.class));
    }
}
