package com.example.gerenciador_salas.security;

import com.example.gerenciador_salas.model.Usuario;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.util.Date;

@Service
public class TokenService {

    @Value("${jwt.secret}")
    private String secret;

    private SecretKey getKey() {
        return Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
    }

    // Gera um novo token JWT
    public String generateToken(Authentication authentication) {
        Usuario principal = (Usuario) authentication.getPrincipal();
        Instant now = Instant.now();
        // Token expira em 2 horas
        Instant expiration = now.plusSeconds(7200);

        return Jwts.builder()
                .subject(principal.getLogin())
                .issuedAt(Date.from(now))
                .expiration(Date.from(expiration))
                .signWith(getKey())
                .compact();
    }

    // Valida o token e extrai o login (subject)
    public String getLoginFromToken(String token) {
        try {
            Claims claims = Jwts.parser()
                    .verifyWith(getKey())
                    .build()
                    .parseSignedClaims(token)
                    .getPayload();

            return claims.getSubject();
        } catch (Exception e) {
            // Token inválido (expirado, assinatura errada, etc.)
            return null;
        }
    }
}