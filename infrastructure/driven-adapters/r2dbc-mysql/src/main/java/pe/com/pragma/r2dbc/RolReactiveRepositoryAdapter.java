package pe.com.pragma.r2dbc;

import pe.com.pragma.model.rol.Rol;
import pe.com.pragma.model.rol.gateways.RolRepository;
import pe.com.pragma.r2dbc.entity.RolEntity;
import pe.com.pragma.r2dbc.helper.ReactiveAdapterOperations;
import org.reactivecommons.utils.ObjectMapper;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Repository
public class RolReactiveRepositoryAdapter extends ReactiveAdapterOperations<
        Rol,
        RolEntity,
        Long,
        RolReactiveRepository
        > implements RolRepository {

    private final RolReactiveRepository rolReactiveRepository;
    private final ObjectMapper mapper;

    public RolReactiveRepositoryAdapter(RolReactiveRepository rolReactiveRepository, ObjectMapper mapper) {
        super(rolReactiveRepository, mapper, d -> mapper.map(d, Rol.class));
        this.rolReactiveRepository = rolReactiveRepository;
        this.mapper = mapper;
    }

    @Override
    public Mono<Rol> getRolByName(String name) {
        return null;
    }

    @Override
    public Mono<Rol> saveRol(Rol rol) {
        return null;
    }

    @Override
    public Mono<Rol> getRolByUniqueId(String uniqueId) {
        return rolReactiveRepository.findById(Long.valueOf(uniqueId))
                .map(rolEntity -> mapper.map(rolEntity, Rol.class))
                .switchIfEmpty(Mono.error(new IllegalArgumentException("Rol no encontrado con id=" + uniqueId)));
    }

    @Override
    public Mono<Void> deleteRolByUniqueId(String uniqueId) {
        return null;
    }

    @Override
    public Flux<Rol> getAllRoles() {
        return null;
    }
}
