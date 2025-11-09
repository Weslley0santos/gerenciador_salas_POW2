package com.example.gerenciador_salas.controller;

import com.example.gerenciador_salas.dto.RecursoCreateDto;
import com.example.gerenciador_salas.dto.RecursoDto;
import com.example.gerenciador_salas.service.RecursoService;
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

@Tag(name = "Recursos", description = "Endpoints para gerenciar Recursos (Projetor, AC, etc.)")
@RestController
@RequestMapping("/api/v1/recursos")
@SecurityRequirement(name = "bearerAuth") // <-- ADICIONE ESTA LINHA
public class RecursoController {

    private final RecursoService recursoService;

    public RecursoController(RecursoService recursoService) {
        this.recursoService = recursoService;
    }

    @Operation(summary = "Criar novo recurso")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Recurso criado com sucesso"),
            @ApiResponse(responseCode = "400", description = "Dados inválidos"),
            @ApiResponse(responseCode = "409", description = "Recurso com este nome já existe")
    })
    @PostMapping
    public ResponseEntity<RecursoDto> criarRecurso(@Valid @RequestBody RecursoCreateDto dto) {
        RecursoDto recursoCriado = recursoService.criarRecurso(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(recursoCriado);
    }

    @Operation(summary = "Listar todos os recursos")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Lista de recursos retornada")
    })
    @GetMapping
    public ResponseEntity<List<RecursoDto>> listarRecursos() {
        return ResponseEntity.ok(recursoService.listarRecursos());
    }

    @Operation(summary = "Buscar recurso por ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Recurso encontrado"),
            @ApiResponse(responseCode = "404", description = "Recurso não encontrado")
    })
    @GetMapping("/{id}")
    public ResponseEntity<RecursoDto> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(recursoService.buscarPorId(id));
    }

    @Operation(summary = "Atualizar recurso existente")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Recurso atualizado com sucesso"),
            @ApiResponse(responseCode = "400", description = "Dados inválidos"),
            @ApiResponse(responseCode = "404", description = "Recurso não encontrado"),
            @ApiResponse(responseCode = "409", description = "Nome já em uso por outro recurso")
    })
    @PutMapping("/{id}")
    public ResponseEntity<RecursoDto> atualizarRecurso(@PathVariable Long id, @Valid @RequestBody RecursoCreateDto dto) {
        RecursoDto recursoAtualizado = recursoService.atualizarRecurso(id, dto);
        return ResponseEntity.ok(recursoAtualizado);
    }

    @Operation(summary = "Deletar recurso")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Recurso deletado com sucesso"),
            @ApiResponse(responseCode = "404", description = "Recurso não encontrado"),
            @ApiResponse(responseCode = "409", description = "Recurso está em uso e não pode ser deletado")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarRecurso(@PathVariable Long id) {
        recursoService.deletarRecurso(id);
        return ResponseEntity.noContent().build();
    }
}