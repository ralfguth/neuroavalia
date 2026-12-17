# Método de pré-diagnóstico

Este documento descreve as regras implementadas em `MotorPreDiagnostico` e nos corretores. Os testes que as fixam estão em `backend/src/test`.

O que vem da literatura está marcado com a referência. O que é escolha do projeto está marcado como tal.

## 1. Correção de cada instrumento

**ASRS-18 v1.1** (Kessler et al., 2005)
- Faixa sombreada: itens 1, 2, 3, 9, 12, 16 e 18 a partir de "algumas vezes". Os demais a partir de "frequentemente".
- Parte A positiva com 4 ou mais dos 6 primeiros itens na faixa sombreada.
- Subescalas brutas: desatenção (itens 1 a 4 e 7 a 11) e hiperatividade e impulsividade (5, 6 e 12 a 18).
- Escolha do projeto: a Parte A completa já basta para entrar no cruzamento, porque ela é o rastreio validado.

**AQ-50** (Baron-Cohen et al., 2001; Woodbury-Smith et al., 2005)
- Concordar, total ou parcialmente, vale 1 ponto nos 24 itens de chave direta. Discordar vale 1 ponto nos outros 26.
- 26 ou mais: rastreio positivo em amostra clínica. 32 ou mais: faixa elevada.
- Cinco subescalas de 10 itens.

**Critérios DSM-5-TR de TDAH** (APA)
- 5 ou mais sintomas em um domínio, a partir de 17 anos, e critérios B a E presentes.
- Apresentação combinada, predominantemente desatenta ou predominantemente hiperativa e impulsiva.

**Critérios DSM-5-TR de TEA** (APA)
- A1 a A3 presentes, pelo menos 2 de B1 a B4, e C a E presentes.

**Escores Wechsler** (Wechsler; Rimm, Gilman e Silverman, 2008)
- Critério psicométrico de AH: QIT ou GAI de 130 ou mais (2 desvios padrão).
- Índice de raciocínio elevado: ICV ou IOP de 130 ou mais, com QIT e GAI abaixo de 130.
- Discrepância: maior entre ICV e IOP menos o menor entre IMO e IVP. Significativa a partir de 23 pontos (1,5 desvio padrão). A regra vem da literatura de AH com a WISC-IV. O uso em adultos é extrapolação do projeto.

Instrumento incompleto não entra no cruzamento, exceto a Parte A da ASRS.

## 2. Grau por condição

| Condição | Compatível | Indícios | Sem indícios |
|---|---|---|---|
| TDAH | Critérios DSM atendidos | Sintomas DSM suficientes sem B a E, ou ASRS positiva | Instrumentos aplicados sem nenhum dos anteriores |
| TEA | Critérios DSM atendidos | Critérios A e B sem C a E, ou AQ de 26 ou mais | Idem |
| AH | QIT ou GAI de 130 ou mais | ICV ou IOP de 130 ou mais | Escores abaixo disso |

Sem nenhum instrumento concluído da condição, o grau é "sem dados".

Escolha do projeto: quando o registro clínico não confirma um rastreio positivo, o grau fica em "indícios", e não em "sem indícios". A razão é a compensação descrita em pessoas com AH (Webb et al., 2016).

## 3. Condições associadas

Aparecem quando duas ou mais condições têm pelo menos "indícios". Com as três, aparece só a combinação tripla.

| Combinação | Referências |
|---|---|
| AH e TDAH | Reis, Baum e Burke (2014); Webb et al. (2016) |
| AH e TEA | Reis, Baum e Burke (2014); Webb et al. (2016) |
| TDAH e TEA | DSM-5; Lai et al. (2019) |
| As três | Reis et al. (2014); Webb et al. (2016); Lai et al. (2019) |

## 4. Pontos de atenção

| Alerta | Quando aparece | Referências |
|---|---|---|
| Discrepância cognitiva | Discrepância WAIS de 23 ou mais | Rimm et al. (2008); Theiling e Petermann (2016) |
| Possível mascaramento de TDAH | AH com pelo menos indícios, discrepância significativa e TDAH sem indícios ou sem dados | Webb et al. (2016); Reis et al. (2014) |
| Rastreio de TDAH não confirmado com AH | AH com indícios, ASRS positiva e critérios DSM não atendidos | Webb et al. (2016) |
| Rastreio de TEA não confirmado com AH | AH com indícios, AQ de 26 ou mais e critérios DSM não atendidos | Hull et al. (2017); Webb et al. (2016) |
| AQ elevado com AH | AH com indícios e AQ de 26 ou mais | Baron-Cohen et al. (2001) |

## 5. Limites conhecidos

- A combinação das regras não foi validada com dados clínicos. Medir sensibilidade e especificidade exige estudo com diagnóstico de referência e aprovação em comitê de ética.
- Citações conferidas na fonte: Kessler et al. (2005), Lai et al. (2019), Reis, Baum e Burke (2014), Theiling e Petermann (2016) e o livro organizado por VanTassel-Baska (2008), onde está o capítulo de Rimm, Gilman e Silverman. A autoria do capítulo e as demais referências ainda não foram conferidas.
- O repositório não traz o texto dos itens (ADR 003).
