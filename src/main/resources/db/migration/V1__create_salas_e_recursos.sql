-- Tabela de Salas (baseada na sua entidade SalaService.java)
CREATE TABLE salas (
                       id BIGSERIAL PRIMARY KEY,
                       nome VARCHAR(100) NOT NULL UNIQUE,
                       capacidade INT NOT NULL,
                       local VARCHAR(255),
                       disponivel BOOLEAN NOT NULL DEFAULT true
);

-- Tabela de Recursos (para o N:N)
CREATE TABLE recurso (
                         id BIGSERIAL PRIMARY KEY,
                         nome VARCHAR(100) NOT NULL UNIQUE
);

-- Tabela de Junção (N:N)
CREATE TABLE sala_recurso (
                              sala_id BIGINT NOT NULL,
                              recurso_id BIGINT NOT NULL,
                              PRIMARY KEY (sala_id, recurso_id),
                              FOREIGN KEY (sala_id) REFERENCES salas (id) ON DELETE CASCADE,
                              FOREIGN KEY (recurso_id) REFERENCES recurso (id) ON DELETE CASCADE
);