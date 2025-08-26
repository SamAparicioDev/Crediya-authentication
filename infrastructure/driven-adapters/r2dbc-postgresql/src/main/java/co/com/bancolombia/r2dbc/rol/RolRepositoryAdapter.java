package co.com.bancolombia.r2dbc.rol;

import co.com.bancolombia.model.rol.Rol;
import co.com.bancolombia.model.rol.gateways.RolRepository;
import co.com.bancolombia.r2dbc.helper.ReactiveAdapterOperations;
import org.springframework.stereotype.Repository;

@Repository
public class RolRepositoryAdapter extends ReactiveAdapterOperations<Rol, RolEntity, Long, RolEntityRepository> implements RolRepository {
    public RolRepositoryAdapter(RolEntityRepository repository, org.reactivecommons.utils.ObjectMapper mapper) {
        super(repository, mapper, d -> mapper.map(d, Rol.class));
    }
}
