package com.example.gerenciador_salas.service;

import com.example.gerenciador_salas.dto.RecursoCreateDto;
import com.example.gerenciador_salas.dto.RecursoDto;
import com.example.gerenciador_salas.exception.BusinessRuleException;
import com.example.gerenciador_salas.exception.ResourceNotFoundException;
import com.example.gerenciador_salas.model.Recurso;
import com.example.gerenciador_salas.repository.RecursoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class RecursoService {

    private final RecursoRepository recursoRepository;

    public RecursoService(RecursoRepository recursoRepository) {
        this.recursoRepository = recursoRepository;
    }

    @Transactional
    public RecursoDto criarRecurso(RecursoCreateDto dto) {
        recursoRepository.findByNome(dto.getNome()).ifPresent(r -> {
            throw new BusinessRuleException("Já existe um recurso com o nome: " + dto.getNome());
        });

        Recurso recurso = new Recurso(dto.getNome());
        Recurso recursoSalvo = recursoRepository.save(recurso);
        return toDto(recursoSalvo);
    }

    @Transactional(readOnly = true)
    public List<RecursoDto> listarRecursos() {
        return recursoRepository.findAll().stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public RecursoDto buscarPorId(Long id) {
        Recurso recurso = findRecursoById(id);
        return toDto(recurso);
    }

    @Transactional
    public RecursoDto atualizarRecurso(Long id, RecursoCreateDto dto) {
        Recurso recurso = findRecursoById(id);

        recursoRepository.findByNome(dto.getNome()).ifPresent(r -> {
            if (!r.getId().equals(id)) {
                throw new BusinessRuleException("Já existe outro recurso com o nome: " + dto.getNome());
            }
        });

        recurso.setNome(dto.getNome());
        Recurso recursoAtualizado = recursoRepository.save(recurso);
        return toDto(recursoAtualizado);
    }

    @Transactional
    public void deletarRecurso(Long id) {
        Recurso recurso = findRecursoById(id);

        // BOA PRÁTICA: Validar se o recurso está sendo usado antes de deletar.
        // O JPA carrega o Set<Sala> (mesmo com FetchType.LAZY) quando chamamos .isEmpty()
        if (!recurso.getSalas().isEmpty()) {
            throw new BusinessRuleException("Não é possível excluir o recurso. Ele está associado a " +
                    recurso.getSalas().size() + " sala(s).");
        }

        recursoRepository.delete(recurso);
    }

    // --- MÉTODOS AUXILIARES ---

    // Busca a entidade (uso interno)
    private Recurso findRecursoById(Long id) {
        return recursoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Recurso não encontrado com o ID: " + id));
    }

    // Converte Entidade -> DTO
    private RecursoDto toDto(Recurso recurso) {
        RecursoDto dto = new RecursoDto();
        dto.setId(recurso.getId());
        dto.setNome(recurso.getNome());
        return dto;
    }
}