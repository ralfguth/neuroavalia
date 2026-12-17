# ADR 003. Conteúdo licenciado fica fora do repositório

**Status:** aceito
**Data:** 2026-12

## Contexto

O projeto é publicado como portfólio, sob licença MIT. Três fontes de conteúdo usadas pelo sistema são protegidas por direito autoral:

- **ASRS-18 v1.1.** Copyright da OMS. A versão de 18 itens exige permissão, concedida pela NYU.
- **AQ-50.** Autism Research Centre, Universidade de Cambridge. Uso comercial e adaptação, inclusive tradução, exigem permissão.
- **Critérios do DSM-5-TR.** American Psychiatric Association. A reprodução exige licença.

Uma tradução ou paráfrase desses textos é obra derivada e não pode ser publicada sem autorização.

## Decisão

- O texto dos itens da ASRS e do AQ foi trocado por "Item N".
- Os critérios do DSM aparecem só pelo identificador, como "Critério A1, sintoma 3" ou "Critério B".
- Continuam no código a estrutura de cada instrumento (quantidade de itens, seções, opções de resposta) e as regras de correção (chaves, faixas e pontos de corte). No entendimento do autor, métodos e procedimentos não são protegidos por direito autoral (Lei 9.610/98, artigo 8º), e essas regras estão publicadas nos artigos citados. Os titulares são estrangeiros, e isto não é parecer jurídico.
- Da escala Wechsler, o sistema só recebe escores compostos. Nenhum item, tabela normativa ou regra de conversão é reproduzido.
- O teste `CatalogoInstrumentosTest` impede que o texto dos itens volte ao catálogo.

## Consequências

- O sistema roda e demonstra toda a arquitetura, a correção e o motor de pré-diagnóstico, mas não serve para aplicar os instrumentos a pacientes.
- Para uso real, seria preciso obter as licenças (ver [licencas.md](../licencas.md)) e colocar os textos das versões brasileiras validadas no catálogo.
