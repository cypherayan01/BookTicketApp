package com.ayan.ticketing.show.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI showServiceOpenAPI() {
        return new OpenAPI().info(new Info()
            .title("Show Service API")
            .version("v1")
            .description("Manages shows, venues, and seat layouts for BookTicketApp"));
    }
}
