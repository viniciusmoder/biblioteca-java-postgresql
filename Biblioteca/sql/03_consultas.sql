SELECT codigo,
       titulo,
       tipo,
       CASE WHEN disponivel THEN 'disponivel' ELSE 'emprestado' END AS situacao
FROM item
ORDER BY codigo;

SELECT u.nome AS usuario,
       i.titulo AS item,
       e.data_retirada,
       e.data_devolucao_prevista
FROM emprestimo e
JOIN usuario u ON u.id = e.usuario_id
JOIN item i ON i.id = e.item_id
WHERE e.data_devolucao IS NULL
ORDER BY u.nome;

SELECT u.nome AS usuario,
       SUM(e.valor_multa) AS total_multas
FROM emprestimo e
JOIN usuario u ON u.id = e.usuario_id
GROUP BY u.nome
ORDER BY total_multas DESC;

SELECT i.codigo,
       i.titulo,
       i.tipo
FROM item i
LEFT JOIN emprestimo e ON e.item_id = i.id
WHERE e.id IS NULL
ORDER BY i.codigo;
