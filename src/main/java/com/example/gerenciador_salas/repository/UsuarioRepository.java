package com.example.gerenciador_salas.repository;

import com.example.gerenciador_salas.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Repository;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    // Método usado pelo Spring Security para buscar o usuário pelo login
    UserDetails findByLogin(String login);
}