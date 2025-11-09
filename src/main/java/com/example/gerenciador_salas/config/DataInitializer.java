package com.example.gerenciador_salas.config;

import com.example.gerenciador_salas.model.Usuario;
import com.example.gerenciador_salas.repository.UsuarioRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataInitializer implements CommandLineRunner {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    public DataInitializer(UsuarioRepository usuarioRepository, PasswordEncoder passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) throws Exception {
        // Garante que o usuário 'admin' exista
        if (usuarioRepository.findByLogin("admin") == null) {
            String senhaCriptografada = passwordEncoder.encode("admin");
            Usuario admin = new Usuario("admin", senhaCriptografada, Usuario.Role.ADMIN);
            usuarioRepository.save(admin);
            System.out.println(">>> Usuário 'admin' criado com sucesso!");
        } else {
            System.out.println(">>> Usuário 'admin' já existente.");
        }
    }
}