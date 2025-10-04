package com.example.mascotas2.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(
  info = @Info(
    title = "API Mascotas",
    version = "1.0.0",
    description = "Microservicio de Mascotas (Productos/Ventas/Detalle) con HATEOAS",
    contact = @Contact(name = "Alberto Díaz")
  )
)
public class OpenApiConfig {}
