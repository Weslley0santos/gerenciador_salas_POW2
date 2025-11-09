package com.example.gerenciador_salas.exception;

// Usada para erros 409 (Conflito) ou 400 (Regra de negócio)
public class BusinessRuleException extends RuntimeException {
    public BusinessRuleException(String message) {
        super(message);
    }
}