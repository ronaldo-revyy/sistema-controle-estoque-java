CREATE DATABASE IF NOT EXISTS estoque_loja
CHARACTER SET utf8mb4
COLLATE utf8mb4_unicode_ci;

USE estoque_loja;

CREATE TABLE produtos (
    id INT PRIMARY KEY AUTO_INCREMENT,
    tipo VARCHAR(30) NOT NULL,
    nome VARCHAR(100) NOT NULL,
    preco_base DOUBLE NOT NULL,
    quantidade INT NOT NULL,
    ativo BOOLEAN NOT NULL DEFAULT TRUE,
    validade DATE NULL,
    garantia_meses INT NULL
);

CREATE TABLE movimentacoes (
    id INT PRIMARY KEY AUTO_INCREMENT,
    produto_id INT NOT NULL,
    tipo_mov VARCHAR(20) NOT NULL,
    qtd INT NOT NULL,
    datahora TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    obs VARCHAR(200),

    CONSTRAINT fk_movimentacoes_produtos
    FOREIGN KEY (produto_id) REFERENCES produtos(id)
);

INSERT INTO produtos 
(tipo, nome, preco_base, quantidade, ativo, validade, garantia_meses)
VALUES
('PERECIVEL', 'Leite Integral', 6.50, 15, TRUE, '2026-05-10', NULL),
('PERECIVEL', 'Iogurte Natural', 4.99, 8, TRUE, '2026-05-03', NULL),
('ELETRONICO', 'Mouse Gamer', 89.90, 25, TRUE, NULL, 12),
('ELETRONICO', 'Teclado Mecânico', 199.90, 10, TRUE, NULL, 24);

INSERT INTO movimentacoes
(produto_id, tipo_mov, qtd, obs)
VALUES
(1, 'ENTRADA', 15, 'Estoque inicial'),
(2, 'ENTRADA', 8, 'Estoque inicial'),
(3, 'ENTRADA', 25, 'Estoque inicial'),
(4, 'ENTRADA', 10, 'Estoque inicial');