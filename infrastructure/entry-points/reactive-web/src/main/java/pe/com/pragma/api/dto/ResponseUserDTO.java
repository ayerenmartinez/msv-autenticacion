package pe.com.pragma.api.dto;

import pe.com.pragma.model.rol.Rol;

import java.math.BigDecimal;

public record ResponseUserDTO(
         Long idUser,
         String name,
         String lastname,
         String birthDate,
         String address,
         String phone,
         String identityDocument,
         BigDecimal baseSalary,
         String email,
         ResponseRolDTO rol
) {
}
