# ADR 002. O sistema apoia a decisão clínica e não emite diagnóstico

**Status:** aceito
**Data:** 2026-12

## Contexto

O pedido inicial era um "pré-diagnóstico". Não existe instrumento validado que detecte dupla excepcionalidade a partir de escalas, e um software que sugere diagnóstico pode ser enquadrado como dispositivo médico.

## Decisão

- O sistema classifica cada condição em quatro graus: sem dados, sem indícios, indícios e compatível. "Compatível" só aparece quando os critérios registrados pelo clínico (DSM-5-TR) ou o critério psicométrico (WAIS) estão atendidos. Rastreio sozinho nunca passa de "indícios".
- Toda conclusão cita a referência que a sustenta. O teste `todaSaidaCitaReferencia` garante isso.
- Combinações de condições aparecem como "hipótese a investigar", exceto quando todas as condições estão em grau compatível.
- O relatório sempre traz o aviso de que não é diagnóstico.

## Consequências

- O valor está em organizar a evidência e apontar padrões descritos na literatura, não em decidir pelo clínico.
- Os limites numéricos dos alertas vêm da literatura citada, mas a forma de combiná-los é uma escolha do projeto e precisa de validação com dados reais antes de qualquer alegação de eficácia.
