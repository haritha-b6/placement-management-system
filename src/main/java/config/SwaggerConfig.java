package com.haritha.placementmanagementsystem.config;

import io.swagger.v3.oas.models.ExternalDocumentation;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI placementManagementOpenAPI() {

        return new OpenAPI()
                .info(new Info()
                        .title("Placement Management System API")
                        .version("1.0")
                        .description("Placement Management System Backend APIs")
                        .contact(new Contact()
                                .name("Haritha")
                                .email("haritha@example.com")))
                .externalDocs(new ExternalDocumentation()
                        .description("Placement Management System"));
    }
}