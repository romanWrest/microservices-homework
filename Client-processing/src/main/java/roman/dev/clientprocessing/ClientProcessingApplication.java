package roman.dev.clientprocessing;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
@OpenAPIDefinition(
        info = @Info(
                title = "T1 products API",
                version = "1.0",
                description = "API for Bank products",
                contact = @Contact(name = "Junior Dev Team")
        )
)
public class ClientProcessingApplication {

    public static void main(String[] args) {
        SpringApplication.run(ClientProcessingApplication.class, args);
    }

}
