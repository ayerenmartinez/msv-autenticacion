package pe.com.pragma.model.rol.gateways;

import pe.com.pragma.model.rol.Rol;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface RolRepository {
    Mono<Rol> getRolByName(String name);
    Mono<Rol> saveRol(Rol rol);
    Mono<Rol> getRolByUniqueId(String uniqueId);
    Mono<Void> deleteRolByUniqueId(String uniqueId);
    Flux<Rol> getAllRoles();

}
