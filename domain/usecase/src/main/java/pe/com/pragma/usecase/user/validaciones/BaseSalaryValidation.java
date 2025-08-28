package pe.com.pragma.usecase.user.validaciones;

import pe.com.pragma.model.user.User;
import reactor.core.publisher.Mono;

import java.math.BigDecimal;

public class BaseSalaryValidation implements UserValidator{
    @Override
    public Mono<Void> validate(User user) {
        BigDecimal minSalary = BigDecimal.ZERO;
        BigDecimal maxSalary = new BigDecimal("15000000");
        if (user.getBaseSalary() == null
                || user.getBaseSalary().compareTo(minSalary) <= 0
                || user.getBaseSalary().compareTo(maxSalary) > 0) {
            throw new BusinessValidationException("El salario base debe estar entre 0 y 15,000,000");
        }
        return Mono.empty();
    }
}
