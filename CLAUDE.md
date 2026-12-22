# BugTracker

Java 21 + Maven, CLI, em memória (sem banco, sem Spring). Pacote `br.com.joao.bugtracker`. Repo: jmpsimas/BugTracker, branch `main`.

## Comandos
- Testes: `mvn -q clean test` (CI: `.github/workflows/ci.yml`)
- Executar: `mvn -q compile && java -cp target/classes br.com.joao.bugtracker.Main`

## Arquitetura
`Bug` (validação no construtor) → `BugRepositorio` (memória) → `BugService` (regras) → `Main` (menu; `executar` testável com Scanner/PrintStream).

## Regras de trabalho
- Seja objetivo; não explique o óbvio nem repita o que já foi dito.
- Execute tarefas técnicas diretamente quando autorizado; não pergunte o que o projeto responde.
- Leia só os arquivos necessários; evite comandos redundantes; não cole código no chat sem pedido.
- Preserve funcionalidades existentes; rode `mvn -q clean test` após mudanças relevantes.
- Não invente resultados: informe testes, hashes e CI reais.
- Peça autorização antes de operações destrutivas (force-push, apagar, reset) ou com custo.
- Commits pequenos por funcionalidade (`feat:`, `fix:`, `test:`, `docs:`, `ci:`), na `main` (repo pessoal, sem PR).
- Antes de cada commit, mostre o `git diff` e a mensagem proposta e espere a aprovação do João. Push só depois do commit aprovado.
- Autoria: código produzido pelo Claude fica em nome do Claude; trabalho conjunto mantém o trailer `Co-Authored-By`. A identidade do João vem só da configuração pessoal dele, nunca deste repositório.
- Nunca reescreva o histórico: sem `rebase`, `amend` de commit já enviado, `reset` ou force-push. Não crie commits só para aumentar contribuições.
- Testes novos acompanham cada comportamento novo; mensagens de erro ao usuário em português.

## Modelos
- Principal: Sonnet (esforço médio). Leitura/busca simples: subagente `leitor-haiku`. Opus (`arquiteto-opus`) só para arquitetura ou depuração que o Sonnet não resolveu. Não há troca automática do modelo principal; `/model opusplan` é manual.

## Economia de tokens
- Tarefa simples: resolva direto, sem subagente. Haiku só se delegar reduzir de fato o contexto principal; Opus só para problema realmente complexo.
- Não releia arquivos já analisados e sem alterações; leia só os trechos relevantes.
- Evite buscas e chamadas repetidas; agrupe operações independentes na mesma chamada.
- Não repita explicações, planos ou código já apresentados.
- Tarefa autorizada: execute sem confirmações intermediárias, exceto commit e push, que pedem revisão.
- Respostas objetivas: alterações, testes e impedimentos.
- Nunca sacrifique segurança, qualidade ou testes para economizar tokens.
