package com.example.cursosweb.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

/**
 * Configura el cliente HTTP (RestClient) que usan los DAO para llamar al servicio web.
 * La dirección base se lee de application.properties (api.base-url).
 */
//por si se te olvida: http://localhost:8081 y .\mvnw.cmd spring-boot:run
@Configuration
public class ApiConfig {

    @Bean
    public RestClient restClient(@Value("${api.base-url}") String direccionBase) {
        return RestClient.builder().baseUrl(direccionBase).build();
    }
}
