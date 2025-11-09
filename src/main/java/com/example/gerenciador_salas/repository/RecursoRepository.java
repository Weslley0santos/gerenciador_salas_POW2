package com.example.gerenciador_salas.repository;

import com.example.gerenciador_salas.model.Recurso;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional; // Adicionar este import
import java.util.Set;

@Repository
public interface RecursoRepository extends JpaRepository<Recurso, Long> {

    // Busca um conjunto de recursos por seus IDs (usado pelo SalaService)
    Set<Recurso> findAllByIdIn(Set<Long> ids);

    // Método para verificar nome duplicado (usado pelo RecursoService)
    Optional<Recurso> findByNome(String nome);
}