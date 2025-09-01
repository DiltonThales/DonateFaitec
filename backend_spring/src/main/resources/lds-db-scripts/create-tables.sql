ALTER TABLE usuario
ADD COLUMN data_criacao TIMESTAMP DEFAULT now();

CREATE TABLE usuario_model (
    id SERIAL PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL UNIQUE,
    senha VARCHAR(100) NOT NULL,
    telefone VARCHAR(20),
    cpf VARCHAR(20),
    doadora BOOLEAN DEFAULT false,
    receptora BOOLEAN DEFAULT false,
    profissional BOOLEAN DEFAULT false,
    latitude DOUBLE PRECISION,
    longitude DOUBLE PRECISION,
    data_criacao TIMESTAMP DEFAULT now(),
    cidade_id INT
);
