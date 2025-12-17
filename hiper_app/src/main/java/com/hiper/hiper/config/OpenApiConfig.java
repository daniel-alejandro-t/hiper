package com.hiper.hiper.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

/**
 * Configuración de OpenAPI/Swagger para documentación de la API.
 */
@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("API de Gestión de Estudiantes y Calificaciones")
                        .version("1.0.0")
                        .description("API RESTful para gestionar estudiantes, materias, cursos y calificaciones. " +
                                "Permite agregar estudiantes con sus calificaciones (mínimo 5 materias), " +
                                "calcular promedios individuales y generales.")
                        .contact(new Contact()
                                .name("Hiper School")
                                .email("contacto@hiperschool.com"))
                        .license(new License()
                                .name("MIT License")
                                .url("https://opensource.org/licenses/MIT")))
                .servers(List.of(
                        new Server()
                                .url("http://localhost:8080")
                                .description("Servidor de desarrollo local")
                ));
    }
}
