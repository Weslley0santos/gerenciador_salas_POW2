CREATE TABLE usuario (
                         id BIGSERIAL PRIMARY KEY,
                         login VARCHAR(100) NOT NULL UNIQUE,
                         senha VARCHAR(255) NOT NULL,
                         role VARCHAR(50) NOT NULL CHECK (role IN ('ADMIN', 'USER'))
);