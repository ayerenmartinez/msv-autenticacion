package pe.com.pragma.api;

import jakarta.validation.Validator;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import pe.com.pragma.api.dto.CreateUserDTO;
import pe.com.pragma.api.mapper.UserDTOMapper;
import pe.com.pragma.usecase.user.UserUseCase;
import reactor.core.publisher.Mono;
import jakarta.validation.ConstraintViolation;
import java.util.Map;
import java.util.Set;


@Component
@RequiredArgsConstructor
@Slf4j
public class Handler {

    private final UserUseCase userUseCase;
    private final UserDTOMapper userDTOMapper;
    private final Validator validator;

    public Mono<ServerResponse> listenGETUseCase(ServerRequest serverRequest) {
        // useCase.logic();
        return ServerResponse.ok().bodyValue("");
    }

    public Mono<ServerResponse> listenGETOtherUseCase(ServerRequest serverRequest) {
        // useCase2.logic();
        return ServerResponse.ok().bodyValue("");
    }

    public Mono<ServerResponse> listenPOSTUseCase(ServerRequest serverRequest) {
        // useCase.logic();
        return ServerResponse.ok().bodyValue("");
    }

    public Mono<ServerResponse> listenPOSTSaveUser(ServerRequest serverRequest) {
        return serverRequest.bodyToMono(CreateUserDTO.class)
                .doOnNext(dto -> log.info("Request recibido: {}", dto)) // loguea el body recibido
                .flatMap(dto -> {
                    // Validar DTO
                    Set<ConstraintViolation<CreateUserDTO>> violations = validator.validate(dto);
                    if (!violations.isEmpty()) {
                        var errors = violations.stream()
                                .map(v -> Map.of(
                                        "field", v.getPropertyPath().toString(),
                                        "message", v.getMessage()
                                ))
                                .toList();

                        log.warn("Violaciones de validación: {}", errors);

                        return ServerResponse.badRequest()
                                .contentType(MediaType.APPLICATION_JSON)
                                .bodyValue(Map.of(
                                        "status", HttpStatus.BAD_REQUEST.value(),
                                        "errors", errors
                                ));
                    }
                    return userUseCase.saveUser(userDTOMapper.toEntity(dto))
                            .doOnSuccess(user -> log.info("Usuario guardado con éxito: {}", user))
                            .doOnError(err -> log.error("Error al guardar usuario", err))
                            .flatMap(savedUser -> ServerResponse.status(HttpStatus.CREATED)
                                    .contentType(MediaType.APPLICATION_JSON)
                                    .bodyValue(userDTOMapper.toResponseDTO(savedUser))
                            );
                })
                .doOnError(err -> log.error("Error inesperado en el flujo", err)) // captura errores globales
                .doFinally(signal -> log.info("Flujo completado con señal: {}", signal));
    }

}
