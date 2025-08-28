package pe.com.pragma.model.user.gateways;

import pe.com.pragma.model.user.User;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface UserRepository {
    Mono<User> saveUser(User user);
    Mono<User> getUserByEmail(String email);
    Mono<User> getUserById(String identityDocument);
    Flux<User> getAllUsers();
    Mono<Void> deleteUserById(String identityDocument);
}
