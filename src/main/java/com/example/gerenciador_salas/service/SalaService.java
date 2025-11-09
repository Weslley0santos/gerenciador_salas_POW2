package com.example.gerenciador_salas.service;

import com.example.gerenciador_salas.dto.RecursoDto;
import com.example.gerenciador_salas.dto.SalaDto;
import com.example.gerenciador_salas.dto.SalaResponseDto;
import com.example.gerenciador_salas.exception.BusinessRuleException;
import com.example.gerenciador_salas.exception.ResourceNotFoundException;
import com.example.gerenciador_salas.model.Recurso;
import com.example.gerenciador_salas.model.Sala;
import com.example.gerenciador_salas.repository.RecursoRepository;
import com.example.gerenciador_salas.repository.SalaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class SalaService {

    private final SalaRepository salaRepository;
    private final RecursoRepository recursoRepository;

    // Injeção por construtor
    public SalaService(SalaRepository salaRepository,
                       RecursoRepository recursoRepository) {
        this.salaRepository = salaRepository;
        this.recursoRepository = recursoRepository;
    }

    @Transactional
    public SalaResponseDto criarSala(SalaDto dto) {
        salaRepository.findByNome(dto.getNome()).ifPresent(s -> {
            throw new BusinessRuleException("Já existe uma sala com o nome: " + dto.getNome());
        });

        // Lógica de Mapeamento (DTO -> Entidade)
        Sala sala = new Sala();
        sala.setNome(dto.getNome());
        sala.setCapacidade(dto.getCapacidade());
        sala.setLocal(dto.getLocal());

        associarRecursos(sala, dto.getRecursosIds());

        Sala salaSalva = salaRepository.save(sala);

        // Retorna o DTO de Resposta
        return toResponseDto(salaSalva);
    }

    @Transactional(readOnly = true)
    public List<SalaResponseDto> listarSalas() {
        return salaRepository.findAll().stream()
                .map(this::toResponseDto) // Converte cada item
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public SalaResponseDto buscarPorId(Long id) {
        Sala sala = findSalaById(id); // Usa o método privado
        return toResponseDto(sala);
    }

    @Transactional
    public SalaResponseDto atualizarSala(Long id, SalaDto dto) {
        Sala sala = findSalaById(id);

        salaRepository.findByNome(dto.getNome()).ifPresent(s -> {
            if (!s.getId().equals(id)) {
                throw new BusinessRuleException("Já existe outra sala com o nome: " + dto.getNome());
            }
        });

        // Atualiza a entidade com os dados do DTO
        sala.setNome(dto.getNome());
        sala.setCapacidade(dto.getCapacidade());
        sala.setLocal(dto.getLocal());

        associarRecursos(sala, dto.getRecursosIds());

        Sala salaAtualizada = salaRepository.save(sala);
        return toResponseDto(salaAtualizada);
    }

    @Transactional
    public void deletarSala(Long id) {
        Sala sala = findSalaById(id);
        salaRepository.delete(sala);
    }

    @Transactional
    public SalaResponseDto alterarDisponibilidade(Long id, boolean disponivel) {
        Sala sala = findSalaById(id);
        sala.setDisponivel(disponivel);
        Sala salaSalva = salaRepository.save(sala);
        return toResponseDto(salaSalva);
    }

    // --- MÉTODOS AUXILIARES ---

    // Busca a entidade (uso interno)
    private Sala findSalaById(Long id) {
        return salaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Sala não encontrada com o ID: " + id));
    }

    // Associa os recursos (lógica N:N)
    private void associarRecursos(Sala sala, Set<Long> recursosIds) {
        sala.getRecursos().clear();
        if (recursosIds != null && !recursosIds.isEmpty()) {
            Set<Recurso> recursos = recursoRepository.findAllByIdIn(recursosIds);

            if(recursos.size() != recursosIds.size()) {
                throw new ResourceNotFoundException("Um ou mais IDs de recursos não foram encontrados.");
            }
            sala.setRecursos(recursos);
        }
    }

    // --- LÓGICA DE MAPPER (AGORA DENTRO DO SERVICE) ---

    // Converte Entidade Sala -> SalaResponseDto
    private SalaResponseDto toResponseDto(Sala sala) {
        SalaResponseDto dto = new SalaResponseDto();
        dto.setId(sala.getId());
        dto.setNome(sala.getNome());
        dto.setCapacidade(sala.getCapacidade());
        dto.setLocal(sala.getLocal());
        dto.setDisponivel(sala.isDisponivel());

        dto.setRecursos(
                sala.getRecursos().stream()
                        .map(this::toRecursoDto)
                        .collect(Collectors.toSet())
        );
        return dto;
    }

    // Converte Entidade Recurso -> RecursoDto
    private RecursoDto toRecursoDto(Recurso recurso) {
        if (recurso == null) return null;
        RecursoDto dto = new RecursoDto();
        dto.setId(recurso.getId());
        dto.setNome(recurso.getNome());
        return dto;
    }
}