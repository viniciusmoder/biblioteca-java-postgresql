# Sistema de Biblioteca — Java (POO) + PostgreSQL

Resolução da lista de exercícios **Sistema de Biblioteca — Programação Orientada a Objetos (Java) + Banco de Dados (PostgreSQL)**.

A lista tem 3 exercícios:

1. **Java (POO):** sistema de biblioteca com classes, herança e polimorfismo.
2. **Modelagem SQL:** tabelas, chaves e script de criação no PostgreSQL.
3. **Consultas SQL:** 4 consultas sobre os dados modelados no exercício 2.

## Estrutura do repositório

```
.
├── Biblioteca/                  projeto Java
│   ├── src/biblioteca/          código do Exercício 1
│   ├── sql/                     scripts do Exercício 2 e do Exercício 3
│   ├── .classpath               configuração do projeto no Eclipse
│   └── .project
├── Lista de Tarefas - Java + BD.pdf
└── .gitignore
```

---

## Exercício 1 — Sistema de biblioteca em Java

Regras do enunciado:

- **Livro:** prazo de 14 dias, multa de R$ 0,50 por dia de atraso.
- **Revista:** prazo de 7 dias, multa de R$ 1,00 por dia de atraso.
- **Aluno:** até 3 itens simultâneos.
- **Professor:** até 5 itens simultâneos.

### Classes

| Arquivo | Papel |
| --- | --- |
| `ItemBiblioteca.java` | classe abstrata com `codigo`, `titulo`, `disponivel` e os métodos abstratos `prazo()` e `multa()` |
| `Livro.java` | herda de `ItemBiblioteca` e implementa `prazo()` = 14 e `multa()` = 0.50 |
| `Revista.java` | herda de `ItemBiblioteca` e implementa `prazo()` = 7 e `multa()` = 1.00 |
| `Usuario.java` | classe abstrata com `nome`, `quantidadeEmprestada` e o método abstrato `limiteItens()` |
| `Aluno.java` | herda de `Usuario` e implementa `limiteItens()` = 3 |
| `Professor.java` | herda de `Usuario` e implementa `limiteItens()` = 5 |
| `Biblioteca.java` | `cadastrarItem()`, `cadastrarUsuario()`, `emprestar()`, `devolver()` e `listarAcervo()`, com arrays de tamanho fixo |
| `Main.java` | cenário de teste: cadastro, empréstimo bem-sucedido e empréstimo recusado por limite atingido |

Observações sobre a implementação:

- `prazo()` e `multa()` são métodos abstratos (e não atributos comuns), porque o valor varia por tipo de item.
- Não existe `setDisponivel()` público: a disponibilidade só muda como consequência de `emprestar()` e `devolver()`.
- `listarAcervo()` percorre o `ItemBiblioteca[]` em um único laço, sem nenhum `if` verificando o tipo do item — o `toString()` de `ItemBiblioteca` usa `prazo()` e `multa()` para mostrar os dados de cada item.
- Para criar uma categoria nova (por exemplo, DVD) basta criar outra subclasse de `ItemBiblioteca`; nenhum método já escrito precisa ser alterado.

### Como executar

Pelo Eclipse: abra o projeto `Biblioteca`, clique com o botão direito em `Main.java` → **Run As** → **Java Application**.

Pelo terminal (Java 21 ou superior), dentro da pasta `Biblioteca`:

```
javac -d bin src/biblioteca/*.java
java -cp bin biblioteca.Main
```

Trecho da saída esperada:

```
Usuario cadastrado: Ana Souza (limite de 3 itens)
Usuario cadastrado: Carlos Lima (limite de 5 itens)

=== Acervo da biblioteca ===
Codigo: 1 | Titulo: Dom Casmurro | Situacao: disponivel | Prazo: 14 dias | Multa: R$ 0,50 por dia
Codigo: 4 | Titulo: Superinteressante | Situacao: disponivel | Prazo: 7 dias | Multa: R$ 1,00 por dia

=== Emprestimos da aluna ===
Emprestimo realizado: "Dom Casmurro" para Ana Souza (devolver em 14 dias).
Emprestimo realizado: "O Cortico" para Ana Souza (devolver em 14 dias).
Emprestimo realizado: "Superinteressante" para Ana Souza (devolver em 7 dias).
Emprestimo recusado: Ana Souza ja atingiu o limite de 3 itens.

=== Emprestimos do professor ===
Emprestimo realizado: "Grande Sertao: Veredas" para Carlos Lima (devolver em 14 dias).
Emprestimo recusado: "Dom Casmurro" nao esta disponivel.
```

---

## Exercício 2 — Modelagem do banco de dados

Scripts: `Biblioteca/sql/01_criar_tabelas.sql` (criação das tabelas) e `Biblioteca/sql/02_inserir_dados.sql` (dados de teste).

| Tabela | Colunas |
| --- | --- |
| `item` | `id`, `codigo`, `titulo`, `tipo`, `autor`, `edicao`, `disponivel` |
| `usuario` | `id`, `nome`, `tipo`, `limite_itens` |
| `emprestimo` | `id`, `item_id`, `usuario_id`, `data_retirada`, `data_devolucao_prevista`, `data_devolucao`, `valor_multa` |

Decisões de modelagem:

- Chaves primárias com `GENERATED ALWAYS AS IDENTITY`.
- `tipo` restrito por `CHECK (tipo IN (...))` nas tabelas `item` (`livro`, `revista`) e `usuario` (`aluno`, `professor`).
- `item_id` e `usuario_id` são chaves estrangeiras (`REFERENCES item(id)` e `REFERENCES usuario(id)`).
- `data_devolucao` aceita `NULL`, porque o empréstimo fica aberto enquanto o item não volta.
- As tabelas são criadas na ordem `item` → `usuario` → `emprestimo`, porque `emprestimo` depende das outras duas.

Dados de teste inseridos: 5 itens, 2 usuários e 2 empréstimos (um em aberto e um já devolvido, com multa de R$ 3,00).

### Como executar

Com o PostgreSQL instalado, crie o banco e rode os scripts na ordem:

```
createdb -U postgres biblioteca
psql -U postgres -d biblioteca -f Biblioteca/sql/01_criar_tabelas.sql
psql -U postgres -d biblioteca -f Biblioteca/sql/02_inserir_dados.sql
psql -U postgres -d biblioteca -f Biblioteca/sql/03_consultas.sql
```

No pgAdmin: crie o banco, abra o **Query Tool** e execute os arquivos `01`, `02` e `03` nessa ordem.

---

## Exercício 3 — Consultas SQL

Script: `Biblioteca/sql/03_consultas.sql`

1. **Acervo completo:** `SELECT` em `item` com `codigo`, `titulo`, `tipo` e a disponibilidade mostrada como texto com `CASE`.
2. **Empréstimos em aberto:** `JOIN` de `emprestimo` com `usuario` e `item`, filtrando `data_devolucao IS NULL`.
3. **Total de multas por usuário:** `JOIN` de `emprestimo` com `usuario`, `GROUP BY u.nome` e `SUM(valor_multa)`.
4. **Itens nunca emprestados:** `LEFT JOIN` de `item` com `emprestimo` e filtro `WHERE e.id IS NULL`.

Resultados esperados com os dados do Exercício 2:

- Empréstimo em aberto: *Dom Casmurro*, de Ana Souza.
- Multas por usuário: Ana Souza com R$ 0,00 e Carlos Lima com R$ 3,00.
- Itens nunca emprestados: *O Cortiço*, *Grande Sertão: Veredas* e *Ciência Hoje*.

