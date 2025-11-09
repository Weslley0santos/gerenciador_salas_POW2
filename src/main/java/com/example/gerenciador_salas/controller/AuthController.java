package com.example.gerenciador_salas.controller;

import com.example.gerenciador_salas.dto.AuthRequestDto;
import com.example.gerenciador_salas.dto.AuthResponseDto;
import com.example.gerenciador_salas.security.TokenService;
import jakarta.validation.Valid;

import org.springframework.http.HttpStatus; // Importar
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException; // Importar
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap; // Importar
import java.util.Map; // Importar

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final TokenService tokenService;

    public AuthController(AuthenticationManager authenticationManager, TokenService tokenService) {
        this.authenticationManager = authenticationManager;
        this.tokenService = tokenService;
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody @Valid AuthRequestDto authDto) {
        try {
            // Cria o objeto de autenticação
            var usernamePassword = new UsernamePasswordAuthenticationToken(authDto.getLogin(), authDto.getSenha());

            // Autentica (Spring Security valida login e senha)
            Authentication auth = authenticationManager.authenticate(usernamePassword);

            // Gera o token JWT
            String token = tokenService.generateToken(auth);

            // Retorna 200 OK com o token
            return ResponseEntity.ok(new AuthResponseDto(token));

        } catch (BadCredentialsException ex) {
            // --- CORREÇÃO AQUI ---
            // Captura a falha de login e retorna um 401 (Não Autorizado)

            Map<String, String> error = new HashMap<>();
            error.put("status", "401");
            error.put("message", "Credenciais inválidas. Verifique o login e a senha.");

            // Retorna o 401 Unauthorized
            return new ResponseEntity<>(error, HttpStatus.UNAUTHORIZED);
        }
    }
}