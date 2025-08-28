package pe.com.pragma.api.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.servers.Server;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(
        info=@Info(
                title="API AUTENTICACION",
                version = "1.0.0",
                contact = @Contact(
                        name = "Anthony Davis Yeren Martinez",
                        email = "ayerenmartinez@gmail.com"
                )
        ),
        servers = {
                @Server(description = "DEV SERVER", url = "http://localhost:8080"),
                @Server(description = "PROD SERVER", url = "http://api.ayeren.org")
        }
)
public class SwaggerConfig {
}