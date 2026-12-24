# BugTracker

[![CI](https://github.com/jmpsimas/BugTracker/actions/workflows/ci.yml/badge.svg)](https://github.com/jmpsimas/BugTracker/actions/workflows/ci.yml)

Sistema de rastreamento de bugs em Java 21 com Maven, executado pelo terminal. Os dados ficam em memória (sem banco de dados) e o projeto não usa frameworks.

## Funcionalidades

- Cadastrar bugs com título, descrição e gravidade (`BAIXA`, `MEDIA`, `ALTA`)
- Listar todos os bugs
- Listar apenas bugs pendentes (não resolvidos)
- Filtrar bugs por gravidade
- Atualizar o status (`ABERTO`, `EM_ANDAMENTO`, `RESOLVIDO`)
- Remover bugs
- Validação de dados obrigatórios, sem consumir IDs em cadastros inválidos
- Tratamento de entradas inválidas e de interrupção do terminal (Ctrl+D)

## Requisitos

- JDK 21
- Maven 3.9+

## Como executar

```bash
mvn compile
java -cp target/classes br.com.joao.bugtracker.Main
```

## Exemplo de uso

```text
=== BugTracker ===
1 - Cadastrar bug
2 - Listar bugs
3 - Filtrar por gravidade
4 - Atualizar status
5 - Remover bug
6 - Listar pendentes
0 - Sair
Opção: 1
Título: Login falha
Descrição: Erro 500 ao entrar
Gravidade (BAIXA/MEDIA/ALTA): alta
Cadastrado: #1 [ALTA] [ABERTO] Login falha - Erro 500 ao entrar
Opção: 4
ID: 1
Status (ABERTO/EM_ANDAMENTO/RESOLVIDO): resolvido
Atualizado: #1 [ALTA] [RESOLVIDO] Login falha - Erro 500 ao entrar
Opção: 6
Nenhum bug encontrado.
Opção: 3
Gravidade (BAIXA/MEDIA/ALTA): urgente
Erro: Gravidade inválida: 'urgente'. Use: BAIXA/MEDIA/ALTA
```

## Testes

```bash
mvn clean test
```

São 18 testes JUnit 5 (`Bug`, `BugService` e o menu `Main`), executados automaticamente pelo GitHub Actions a cada push na `main`.

## Estrutura

| Classe | Responsabilidade |
|---|---|
| `Gravidade`, `Status` | Enums com os valores permitidos |
| `Bug` | Entidade com validação no construtor |
| `BugRepositorio` | Armazenamento em memória |
| `BugService` | Regras de negócio |
| `Main` | Menu interativo no terminal |

## Versões

- **1.1:** opção de pendentes, correção do consumo de IDs, tratamento de entradas inválidas, 18 testes e CI.
- **1.0:** cadastro, listagem, filtro, status e remoção.

## Uso de inteligência artificial

O BugTracker é um projeto de portfólio desenvolvido com Claude Code (Anthropic), sob minha direção e aprovação. A inteligência artificial foi utilizada na implementação do código, dos testes automatizados e da documentação. O histórico de commits preserva a autoria das contribuições.
