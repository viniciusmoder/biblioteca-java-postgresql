INSERT INTO item (codigo, titulo, tipo, autor, edicao, disponivel) VALUES
    (1001, 'Dom Casmurro', 'livro', 'Machado de Assis', 1, FALSE),
    (1002, 'O Cortiço', 'livro', 'Aluísio Azevedo', 2, TRUE),
    (1003, 'Superinteressante', 'revista', 'Editora Abril', 245, TRUE),
    (1004, 'Grande Sertão: Veredas', 'livro', 'Guimarães Rosa', 3, TRUE),
    (1005, 'Ciência Hoje', 'revista', 'SBPC', 380, TRUE);

INSERT INTO usuario (nome, tipo, limite_itens) VALUES
    ('Ana Souza', 'aluno', 3),
    ('Carlos Lima', 'professor', 5);

INSERT INTO emprestimo (item_id, usuario_id, data_retirada, data_devolucao_prevista, data_devolucao, valor_multa) VALUES
    ((SELECT id FROM item WHERE codigo = 1001),
     (SELECT id FROM usuario WHERE nome = 'Ana Souza'),
     DATE '2025-03-01', DATE '2025-03-15', NULL, 0),
    ((SELECT id FROM item WHERE codigo = 1003),
     (SELECT id FROM usuario WHERE nome = 'Carlos Lima'),
     DATE '2025-02-10', DATE '2025-02-17', DATE '2025-02-20', 3.00);
