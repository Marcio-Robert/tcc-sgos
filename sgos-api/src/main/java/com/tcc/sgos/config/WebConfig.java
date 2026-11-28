package com.tcc.sgos.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * Configuracao global de CORS (Cross-Origin Resource Sharing) para habilitar
 * a comunicacao desacoplada com a camada de apresentacao web em PHP e clientes HTTP.
 */
@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Value("${sgos.cors.allowed-origins:http://localhost:8000,http://127.0.0.1:8000}")
    private String[] allowedOrigins;

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/api/**")
                .allowedOrigins(allowedOrigins)
                .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS", "PATCH")
                .allowedHeaders("*");
    }
}
