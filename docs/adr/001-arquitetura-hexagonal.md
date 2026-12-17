# ADR 001. Arquitetura hexagonal com backend Quarkus e frontend SvelteKit

**Status:** aceito
**Data:** 2026-12

## Contexto

O sistema modela uma ferramenta de consultório. A regra de negócio, que é a correção dos instrumentos e o cruzamento dos resultados, precisa de testes fortes e não pode depender de banco, framework ou interface. O projeto também serve de portfólio de arquitetura hexagonal com Quarkus.

## Decisão

- Backend em Java 21 e Quarkus, com arquitetura hexagonal dividida em contextos: `instrumento`, `avaliacao`, `prediagnostico` e `shared`.
- Cada contexto tem `core/domain`, `core/application` com `port/out` e `usecase` (com `input` quando há comando), e `adapter` com `in`, `out` e `wiring`.
- O core não usa anotações de CDI. Os casos de uso são criados nas classes de `wiring`.
- Contextos conversam só por fachadas em `adapter/in/acl`. O pré-diagnóstico, por exemplo, recebe `Achados` traduzidos pela ACL e não conhece os tipos do contexto Instrumento.
- As exceções de domínio não conhecem HTTP. O `NeuroavaliaExceptionMapper` decide o status.
- Frontend em SvelteKit e TypeScript, como página única. É um adaptador de entrada a mais, que só consome a API REST.
- PostgreSQL, com Flyway. As respostas de cada aplicação ficam em JSONB, porque o formato varia por instrumento e é sempre lido junto com a avaliação.

## Consequências

- A troca de banco ou a criação de outra interface (aplicativo, integração com prontuário) não toca no core.
- O motor de pré-diagnóstico é testado com dados de entrada simples, sem montar respostas de questionário.
- A tradução nas ACLs duplica alguns tipos. É o custo de manter os contextos independentes.
- As respostas saem do navegador e ficam no servidor. Um uso real exigiria tratamento de LGPD.
