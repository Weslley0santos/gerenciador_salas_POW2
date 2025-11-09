package com.example.gerenciador_salas.repository;

import com.example.gerenciador_salas.model.Sala;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface SalaRepository extends JpaRepository<Sala, Long> {

    // Método para verificar nome duplicado
    Optional<Sala> findByNome(String nome);
}