# BugTracker

Sistema de rastreamento de bugs em Java 21 com Maven, executado pelo terminal. Os dados ficam em memória (sem banco de dados) e o projeto não usa frameworks.

## Funcionalidades

- Cadastrar bugs com título, descrição e gravidade (`BAIXA`, `MEDIA`, `ALTA`)
- Listar todos os bugs
- Filtrar bugs por gravidade
- Atualizar o status (`ABERTO`, `EM_ANDAMENTO`, `RESOLVIDO`)
- Remover bugs
- Validação de dados obrigatórios

## Requisitos

- JDK 21
- Maven 3.9+

## Como executar

```bash
mvn compile
java -cp target/classes br.com.joao.bugtracker.Main
```

## Testes

```bash
mvn test
```

São 5 testes JUnit 5 sobre o `BugService`: ids sequenciais, validação, filtro por gravidade, atualização de status e remoção.

## Estrutura

| Classe | Responsabilidade |
|---|---|
| `Gravidade`, `Status` | Enums com os valores permitidos |
| `Bug` | Entidade com validação no construtor |
| `BugRepositorio` | Armazenamento em memória |
| `BugService` | Regras de negócio |
| `Main` | Menu interativo no terminal |
