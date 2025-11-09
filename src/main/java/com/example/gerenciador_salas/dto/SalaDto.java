package com.example.gerenciador_salas.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.Data;
import java.util.Set;

// DTO para Criar ou Atualizar uma Sala (o que a API recebe)
@Data
public class SalaDto {

    @NotBlank(message = "Nome não pode ser vazio")
    @Size(min = 3, max = 100, message = "Nome deve ter entre 3 e 100 caracteres")
    private String nome;

    @NotNull(message = "Capacidade é obrigatória")
    @Positive(message = "Capacidade deve ser um número positivo")
    private Integer capacidade;

    private String local;

    // Ao criar/atualizar, passamos apenas os IDs dos recursos
    private Set<Long> recursosIds;
}