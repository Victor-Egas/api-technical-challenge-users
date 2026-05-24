package com.test.user.jsonplaceholder.configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI userApi() {

        return new OpenAPI()
                .info(new Info().title("User API")
                                .description("API para consumo y almacenamiento de usuarios")
                                .version("1.0"));
    }
}
