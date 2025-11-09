package com.example.gerenciador_salas.security;

import com.example.gerenciador_salas.repository.UsuarioRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class AuthorizationService implements UserDetailsService {

    private final UsuarioRepository usuarioRepository;

    public AuthorizationService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String login) throws UsernameNotFoundException {
        UserDetails user = usuarioRepository.findByLogin(login);
        if (user == null) {
            // Este erro é capturado pelo AuthenticationManager
            throw new UsernameNotFoundException("Usuário não encontrado com o login: " + login);
        }
        return user;
    }
}