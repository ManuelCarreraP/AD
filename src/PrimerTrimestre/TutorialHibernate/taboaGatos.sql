CREATE TABLE gatos (
    id SERIAL PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    raza VARCHAR(100),
    idade INT,
    cor VARCHAR(50),
    peso DECIMAL(5, 2),
    data_adopcion DATE,
    vacinado BOOLEAN DEFAULT FALSE,
    nome_dono VARCHAR(100)
);
