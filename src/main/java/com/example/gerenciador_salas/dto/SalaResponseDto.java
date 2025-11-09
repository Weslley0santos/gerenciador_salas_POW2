package com.example.gerenciador_salas.dto;

import lombok.Data;
import java.util.Set;

// DTO de Resposta (o que a API retorna)
@Data
public class SalaResponseDto {

    private Long id;
    private String nome;
    private Integer capacidade;
    private String local;
    private boolean disponivel;

    // Retorna os DTOs dos recursos aninhados
    private Set<RecursoDto> recursos;
}