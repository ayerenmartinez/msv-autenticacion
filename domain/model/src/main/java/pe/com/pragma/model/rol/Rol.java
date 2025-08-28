package pe.com.pragma.model.rol;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)
public class Rol {
    private Long uniqueId;
    private String name;
    private String description;
}
