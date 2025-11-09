package com.example.gerenciador_salas;

import io.swagger.v3.oas.annotations.OpenAPIDefinition; // <-- Importar
import io.swagger.v3.oas.annotations.enums.SecuritySchemeIn; // <-- Importar
import io.swagger.v3.oas.annotations.enums.SecuritySchemeType; // <-- Importar
import io.swagger.v3.oas.annotations.info.Info; // <-- Importar
import io.swagger.v3.oas.annotations.security.SecurityScheme; // <-- Importar
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

// --- INÍCIO DAS ANOTAÇÕES DE SEGURANÇA DO SWAGGER ---

// Define a configuração geral da API (título, etc.)
@OpenAPIDefinition(info = @Info(title = "Gerenciador de Salas API", version = "v1",
        description = "API para gerenciamento de salas e recursos com autenticação JWT"))
// Define o esquema de segurança que estamos usando (Bearer Token)
@SecurityScheme(
        name = "bearerAuth", // Um nome arbitrário para o esquema
        description = "JWT auth (Bearer Token)",
        scheme = "bearer",
        type = SecuritySchemeType.HTTP, // Tipo HTTP
        bearerFormat = "JWT", // Formato do token
        in = SecuritySchemeIn.HEADER // Onde o token é enviado (no Header)
)
// --- FIM DAS ANOTAÇÕES ---

@SpringBootApplication
public class GerenciadorSalasApplication {

    public static void main(String[] args) {
        SpringApplication.run(GerenciadorSalasApplication.class, args);
    }

}