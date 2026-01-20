package com.project.fitness.Security;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class swaggerConfig {
    @Bean
    public OpenAPI config(){

        return new OpenAPI().info(new Info()
                .title("Fitness Tracking Apis")
                .description("All Api's Regarding Fitness Application")
                .version("V1")
        );
    }
}
