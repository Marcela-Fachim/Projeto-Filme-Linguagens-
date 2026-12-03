# Atividade03 — Catálogo de Filmes

Aplicação de console em **Java** para cadastrar e consultar filmes. Os filmes cadastrados pelo terminal são gravados em um banco **MySQL** (`bd_cinema`) via **JDBC**.

## Diagrama de classes

![Diagrama de classes](diagrama_classes.png)

O modelo segue a hierarquia abaixo:

- `Filme` é a classe base e se relaciona com `Genero` (1 gênero para vários filmes), `Diretor` (1 diretor para vários filmes) e `Ator` (muitos para muitos).
- `FilmeNacional`, `FilmeInternacional` e `Documentario` herdam de `Filme`, cada um com seu atributo próprio (`idioma`, `idiomaOriginal` e `tema`).
- `Main` cuida da interação com o usuário, `FilmeDAO` cuida da gravação no banco e `ConexaoSQL` abre a conexão com o MySQL.

## Tecnologias

- Java 25 (ajuste no `pom.xml` se usar outra versão, como 17 ou 21)
- Maven
- MySQL 8+
- MySQL Connector/J 9.7.0

## Estrutura do projeto

```
Atividade03/
├── pom.xml
├── db_filme.sql                  # script de criação do banco
├── diagrama_classes.png
└── src/main/java/school/sptech/
    ├── Main.java                 # menu e entrada de dados
    ├── FilmeDAO.java             # gravação no banco
    ├── ConexaoSQL.java           # conexão JDBC
    ├── Filme.java
    ├── FilmeNacional.java
    ├── FilmeInternacional.java
    ├── Documentario.java
    ├── Genero.java
    ├── Diretor.java
    └── Ator.java
```

## Banco de dados

O script `db_filme.sql` cria o banco `bd_cinema` com as tabelas:

| Tabela | Descrição |
|---|---|
| `genero` | Gêneros dos filmes |
| `diretor` | Diretores |
| `ator` | Atores |
| `filme` | Dados principais do filme (com chaves estrangeiras para gênero e diretor) |
| `filme_ator` | Relação muitos para muitos entre filmes e atores |
| `filme_nacional` | Idioma, para filmes nacionais |
| `filme_internacional` | Idioma original, para filmes internacionais |
| `documentario` | Tema, para documentários |

## Como executar

1. **Crie o banco.** Abra o `db_filme.sql` no MySQL Workbench (ou outro cliente) e execute o script inteiro.
2. **Configure a conexão.** Em `ConexaoSQL.java`, ajuste os valores para o seu MySQL:

   ```java
   private static final String URL = "jdbc:mysql://localhost:3306/bd_cinema";
   private static final String USUARIO = "root";
   private static final String SENHA = "sua_senha";
   ```

   Se aparecer o erro `Public Key Retrieval is not allowed`, use esta URL:

   ```java
   "jdbc:mysql://localhost:3306/bd_cinema?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=America/Sao_Paulo"
   ```

3. **Baixe as dependências.** No IntelliJ, recarregue o Maven (*Reload All Maven Projects*). Pelo terminal: `mvn clean compile`.
4. **Rode a classe `Main`.**

> Não publique a senha do seu banco em repositórios públicos.

## Como usar

O programa mostra este menu:

```
1 - Cadastrar filme
2 - Listar filmes
3 - Buscar filme por titulo
4 - Sair
```

**Cadastrar filme (opção 1):** o programa pede título, ano, duração, sinopse, nota, gênero, diretor, tipo do filme (nacional, internacional ou documentário) e os atores. Ao final, o filme é gravado no banco.

**Listar filmes (opção 2) e buscar por título (opção 3):** mostram os filmes cadastrados na execução atual do programa.

## Como a gravação funciona

O `FilmeDAO.salvar(filme)` grava tudo em uma única transação, ou seja, ou grava tudo ou não grava nada:

1. Busca o gênero pelo nome; se não existir, insere.
2. Busca o diretor pelo nome e nacionalidade; se não existir, insere.
3. Insere o filme com os ids de gênero e diretor.
4. Insere o tipo do filme em `filme_nacional`, `filme_internacional` ou `documentario`.
5. Para cada ator, busca ou insere em `ator` e cria o vínculo em `filme_ator`.

Se qualquer etapa falhar, a transação é desfeita (`rollback`) e o erro aparece no console.

## Problemas comuns

| Erro | Causa provável |
|---|---|
| `Unknown database 'bd_cinema'` | O `db_filme.sql` não foi executado |
| `Access denied for user 'root'` | Usuário ou senha incorretos em `ConexaoSQL.java` |
| `Communications link failure` | O serviço do MySQL não está rodando |
| `Text block literals are not supported at language level '8'` | O *Language level* do projeto no IntelliJ está abaixo do Java 15 |
| Dependência do MySQL não baixa | Versão incorreta do conector no `pom.xml` (use `9.7.0`) |

## Limitações

- As opções de listar e buscar leem apenas a lista em memória, não o banco.
- Os dados informados não são validados além da conversão de tipos numéricos.
