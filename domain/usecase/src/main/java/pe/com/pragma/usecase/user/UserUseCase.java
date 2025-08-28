package pe.com.pragma.usecase.user;

import lombok.RequiredArgsConstructor;
import pe.com.pragma.model.user.User;
import pe.com.pragma.model.user.gateways.UserRepository;
import pe.com.pragma.usecase.user.validaciones.BaseSalaryValidation;
import pe.com.pragma.usecase.user.validaciones.EmailValidation;
import pe.com.pragma.usecase.user.validaciones.UserValidator;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.List;

@RequiredArgsConstructor
public class UserUseCase{

    private final UserRepository userRepository;


    public Mono<User> saveUser(User user) {
        return validateUser(user)
                .then(Mono.defer(() -> userRepository.saveUser(user)));
    }

    private Mono<Void> validateUser(User user) {
        List<UserValidator> validators = List.of(
                new BaseSalaryValidation(),
                new EmailValidation(userRepository)
        );

        return Flux.fromIterable(validators)
                .flatMap(validator -> validator.validate(user))
                .then();
    }

    public Mono<User> getUserByEmail(String email) {
        return userRepository.getUserByEmail(email);
    }


    public Mono<User> getUserById(String identityDocument) {
        return userRepository.getUserById(identityDocument);
    }


    public Flux<User> getAllUsers() {
        return userRepository.getAllUsers();
    }


    public Mono<Void> deleteUserById(String identityDocument) {
        return userRepository.deleteUserById(identityDocument);
    }
}
