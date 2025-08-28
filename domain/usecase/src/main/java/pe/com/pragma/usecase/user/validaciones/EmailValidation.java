package pe.com.pragma.usecase.user.validaciones;

import lombok.RequiredArgsConstructor;
import pe.com.pragma.model.user.User;
import pe.com.pragma.model.user.gateways.UserRepository;
import reactor.core.publisher.Mono;

@RequiredArgsConstructor
public class EmailValidation implements UserValidator{
    private final UserRepository userRepository;
    @Override
    public Mono<Void> validate(User user) {
        return userRepository.getUserByEmail(user.getEmail())
                .flatMap(existingUser -> Mono.error(
                         new BusinessValidationException("El correo electrónico ya está registrado: " + user.getEmail())
                ))
                .then();
    }
}
