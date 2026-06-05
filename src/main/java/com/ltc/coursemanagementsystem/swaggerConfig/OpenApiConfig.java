package com.ltc.coursemanagementsystem.swaggerConfig;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                // API haqqında ümumi məlumatlar
                .info(new Info()
                        .title("Course Management System - API Sənədləşdirməsi")
                        .version("9.0.0")
                        .description("Bu, Spring Boot 3 üzərində çalışan tətbiqimizin API sənədləşdirməsidir.")
                        .contact(new Contact()
                                .name("Zekeriyya Vakilov")
                                .email("z@domain.com")))
                // Server mühitləri (Local, Test, Prod və s.)
                .servers(List.of(
                        new Server().url("http://localhost:9090").description("Lokal Server")
                ));
    }
}
