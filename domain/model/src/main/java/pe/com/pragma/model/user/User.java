package pe.com.pragma.model.user;
import lombok.*;
import pe.com.pragma.model.rol.Rol;
import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)
public class User {
    private Long idUser;
    private String name;
    private String lastname;
    private String birthDate;
    private String address;
    private String phone;
    private String identityDocument;
    private BigDecimal baseSalary;
    private String email;
    private Rol rol;
}
