package com.iozsa.sistemaferias.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {
    @Bean
    public OpenAPI sistemaFeriasOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Sistema de Controle de Férias API")
                        .description("API REST para gestão de funcionários, férias e dashboard operacional")
                        .version("v1"));
    }
}
