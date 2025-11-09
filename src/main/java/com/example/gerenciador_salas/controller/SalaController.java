package com.example.gerenciador_salas.controller;

import com.example.gerenciador_salas.dto.SalaDto;
import com.example.gerenciador_salas.dto.SalaResponseDto;
import com.example.gerenciador_salas.service.SalaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Salas", description = "Endpoints para gerenciar salas")
@RestController
@RequestMapping("/api/v1/salas") // Boa prática: usar
@SecurityRequirement(name = "bearerAuth") // <-- ADICIONE ESTA LINHA
public class SalaController {

    private final SalaService salaService;

    // Injeção por construtor (sem Mapper)
    public SalaController(SalaService salaService) {
        this.salaService = salaService;
    }

    @Operation(summary = "Criar nova sala")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Sala criada com sucesso"),
            @ApiResponse(responseCode = "400", description = "Dados inválidos"),
            @ApiResponse(responseCode = "409", description = "Conflito (Nome já existe)")
    })
    @PostMapping
    public ResponseEntity<SalaResponseDto> criarSala(@Valid @RequestBody SalaDto dto) {
        // O service JÁ retorna o DTO
        SalaResponseDto salaCriada = salaService.criarSala(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(salaCriada);
    }

    @Operation(summary = "Listar todas as salas")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Lista de salas retornada")
    })
    @GetMapping
    public ResponseEntity<List<SalaResponseDto>> listarSalas() {
        // O service JÁ retorna a lista de DTOs
        List<SalaResponseDto> dtos = salaService.listarSalas();
        return ResponseEntity.ok(dtos);
    }

    @Operation(summary = "Buscar sala por ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Sala encontrada"),
            @ApiResponse(responseCode = "404", description = "Sala não encontrada")
    })
    @GetMapping("/{id}")
    public ResponseEntity<SalaResponseDto> buscarPorId(@PathVariable Long id) {
        SalaResponseDto dto = salaService.buscarPorId(id);
        return ResponseEntity.ok(dto);
    }

    @Operation(summary = "Atualizar sala existente")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Sala atualizada com sucesso"),
            @ApiResponse(responseCode = "400", description = "Dados inválidos"),
            @ApiResponse(responseCode = "404", description = "Sala não encontrada"),
            @ApiResponse(responseCode = "409", description = "Conflito (Nome já existe)")
    })
    @PutMapping("/{id}")
    public ResponseEntity<SalaResponseDto> atualizarSala(@PathVariable Long id, @Valid @RequestBody SalaDto dto) {
        SalaResponseDto salaAtualizada = salaService.atualizarSala(id, dto);
        return ResponseEntity.ok(salaAtualizada);
    }

    @Operation(summary = "Deletar sala")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Sala deletada com sucesso"),
            @ApiResponse(responseCode = "404", description = "Sala não encontrada")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarSala(@PathVariable Long id) {
        salaService.deletarSala(id);
        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Alterar disponibilidade da sala (PATCH)")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Disponibilidade alterada"),
            @ApiResponse(responseCode = "404", description = "Sala não encontrada")
    })
    @PatchMapping("/{id}/disponibilidade")
    public ResponseEntity<SalaResponseDto> alterarDisponibilidade(@PathVariable Long id, @RequestParam boolean disponivel) {
        SalaResponseDto salaAtualizada = salaService.alterarDisponibilidade(id, disponivel);
        return ResponseEntity.ok(salaAtualizada);
    }
}