package roman.dev.creditprocessing;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class CreditProcessingApplication {

    public static void main(String[] args) {
        SpringApplication.run(CreditProcessingApplication.class, args);
    }

}
