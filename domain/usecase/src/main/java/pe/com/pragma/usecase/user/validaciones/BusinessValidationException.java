package pe.com.pragma.usecase.user.validaciones;

public class BusinessValidationException extends RuntimeException {
    public BusinessValidationException(String message) {
        super(message);
    }

}
