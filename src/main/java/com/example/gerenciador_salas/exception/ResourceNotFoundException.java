package com.example.gerenciador_salas.exception;

// Usada para erros 404
public class ResourceNotFoundException extends RuntimeException {
    public ResourceNotFoundException(String message) {
        super(message);
    }
}