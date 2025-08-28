package pe.com.pragma.usecase.rol;

import lombok.RequiredArgsConstructor;
import pe.com.pragma.model.rol.Rol;
import pe.com.pragma.model.rol.gateways.RolRepository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RequiredArgsConstructor
public class RolUseCase implements IRolUseCase{

    private final RolRepository rolRepository;

    @Override
    public Mono<Rol> getRolByName(String name) {
        return rolRepository.getRolByName(name);
    }

    @Override
    public Mono<Rol> saveRol(Rol rol) {
        return rolRepository.saveRol(rol);
    }

    @Override
    public Mono<Rol> getRolByUniqueId(String uniqueId) {
        return rolRepository.getRolByUniqueId(uniqueId);
    }

    @Override
    public Mono<Void> deleteRolByUniqueId(String uniqueId) {
        return rolRepository.deleteRolByUniqueId(uniqueId);
    }

    @Override
    public Flux<Rol> getAllRoles() {
        return rolRepository.getAllRoles();
    }
}
