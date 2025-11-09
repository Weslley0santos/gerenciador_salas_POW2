package com.example.gerenciador_salas.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class AuthRequestDto {
    @NotBlank
    private String login;
    @NotBlank
    private String senha;
}