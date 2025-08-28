package pe.com.pragma.api.dto;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import pe.com.pragma.model.rol.Rol;

import java.math.BigDecimal;

@Schema(description = "DTO para crear un usuario")
public record CreateUserDTO(

        @Schema(description = "Nombre del usuario", example = "Anthony Davis")
        @NotBlank
        String name,

        @Schema(description = "Apellido del usuario", example = "Yeren Martinez")
        @NotBlank
        String lastname,

        @Schema(description = "Fecha de Nacimiento", example = "02/03/1993")
        @NotBlank
        String birthDate,

        @Schema(description = "Dirección del usuario", example = "Av. Siempre Viva 123")
        @NotBlank
        String address,

        @Schema(description = "Teléfono del usuario", example = "+51 987654321")
        @NotBlank
        String phone,

        @Schema(description = "Documento de identidad del usuario", example = "DNI 12345678")
        @NotBlank
        String identityDocument,

        @Schema(description = "Salario base del usuario", example = "1500.00")
        @NotNull
        BigDecimal baseSalary,

        @Schema(description = "Email del usuario", example = "ayerenmartinez@gmail.com")
        @NotBlank
        @Email
        String email,

        @NotNull
        Rol rol

) {
}
