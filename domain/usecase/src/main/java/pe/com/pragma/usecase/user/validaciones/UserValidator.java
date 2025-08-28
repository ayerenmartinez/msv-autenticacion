package pe.com.pragma.usecase.user.validaciones;


import pe.com.pragma.model.user.User;
import reactor.core.publisher.Mono;

public interface UserValidator {
    Mono<Void> validate(User user);
}
