package coursework.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Система управління фітнес-центром")
                        .version("1.0.0")
                        .description(
                                "Веб-застосунок для управління фітнес-центром, " +
                                        "який дозволяє працювати з тренерами, членами клубу, " +
                                        "тренуваннями, записами на тренування та типами тренувань. " +
                                        "Система побудована на базі Spring Boot, Spring Data JPA та PostgreSQL."
                        )
                        .contact(new Contact()
                                .name("Кафедра інформаційних систем")
                                .email("info@opnu.ua")
                        )
                );
    }
}