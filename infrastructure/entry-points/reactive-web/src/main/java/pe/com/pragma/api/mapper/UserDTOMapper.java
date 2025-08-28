package pe.com.pragma.api.mapper;

import org.mapstruct.Mapper;
import pe.com.pragma.api.dto.CreateUserDTO;
import pe.com.pragma.api.dto.ResponseRolDTO;
import pe.com.pragma.api.dto.ResponseUserDTO;
import pe.com.pragma.model.rol.Rol;
import pe.com.pragma.model.user.User;

@Mapper(componentModel = "spring")
public interface UserDTOMapper {
    User toEntity(CreateUserDTO userDTO);
    ResponseUserDTO toResponseDTO(User user);

    default ResponseRolDTO toRolDTO(Rol rol) {
        if (rol == null) return null;
        return new ResponseRolDTO(rol.getUniqueId(), rol.getName(), rol.getDescription());
    }
}
