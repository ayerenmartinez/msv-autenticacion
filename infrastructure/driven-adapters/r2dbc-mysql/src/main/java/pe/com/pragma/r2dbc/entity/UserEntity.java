package pe.com.pragma.r2dbc.entity;


import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;


import java.math.BigDecimal;

@Table(name = "user")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class UserEntity {
    @Id
    @Column("id_user")
    private Long idUser;
    private String name;
    private String lastname;
    private String birthDate;
    private String address;
    private String phone;
    @Column("identity_document")
    private String identityDocument;
    @Column("base_salary")
    private BigDecimal baseSalary;
    private String email;
    @Column("unique_id")
    private Long uniqueId;
}
