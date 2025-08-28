package pe.com.pragma.api;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import org.springdoc.core.annotations.RouterOperation;
import org.springdoc.core.annotations.RouterOperations;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.reactive.function.server.RouterFunction;
import org.springframework.web.reactive.function.server.ServerResponse;
import pe.com.pragma.api.dto.CreateUserDTO;
import pe.com.pragma.api.dto.ResponseUserDTO;
import static org.springframework.web.reactive.function.server.RequestPredicates.POST;
import static org.springframework.web.reactive.function.server.RouterFunctions.route;
import static pe.com.pragma.api.constants.Constants.*;


@Configuration
public class RouterRest {


    @Bean
    @RouterOperations({
            @RouterOperation(
                    path = "/api/v1/users",
                    method = RequestMethod.POST,
                    beanClass = Handler.class,
                    beanMethod = "listenPOSTSaveUser",
                    operation = @Operation(
                            operationId = "createUser",
                            summary = "Crear un usuario",
                            description = "Registra un nuevo usuario en el sistema",
                            tags = {"Usuarios"},
                            requestBody = @io.swagger.v3.oas.annotations.parameters.RequestBody(
                                    required = true,
                                    description = "Datos del usuario a registrar",
                                    content = @Content(
                                            mediaType = "application/json",
                                            schema = @Schema(implementation = CreateUserDTO.class)
                                    )
                            ),
                            responses = {
                                    @ApiResponse(
                                            responseCode = STATUS_CREATED,
                                            description = "Usuario creado",
                                            content = @Content(schema = @Schema(implementation = ResponseUserDTO.class))
                                    ),
                                    @ApiResponse(
                                            responseCode = STATUS_BAD_REQUESTS,
                                            description = "Error de validación"
                                    ),
                                    @ApiResponse(
                                            responseCode = STATUS_CONFLICT,
                                            description = "Error de integridad referencial (FK rol no existente)"
                                    ),
                                    @ApiResponse(
                                            responseCode = STATUS_CONFLICT,
                                            description = "El email ya está registrado"
                                    )
                            }
                    )
            )
    })
    public RouterFunction<ServerResponse> routerFunction(Handler handler) {
        return route(POST("/api/v1/users"),handler::listenPOSTSaveUser);
    }

}
