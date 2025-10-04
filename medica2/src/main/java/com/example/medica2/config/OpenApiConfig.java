package com.example.medica2.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(
  info = @Info(
    title = "API Médica",
    version = "1.0.0",
    description = "Microservicio Médico (Paciente/Doctor/Consulta) con HATEOAS + OpenAPI",
    contact = @Contact(name = "Alberto Díaz")
  )
)
public class OpenApiConfig {}
