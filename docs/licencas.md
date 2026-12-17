# O que um uso real exigiria

Este projeto é portfólio e não tem uso real previsto. O levantamento abaixo registra o que seria necessário para usar o sistema com pacientes. Foi feito em 17/12/2026 com busca na web. Cada linha diz se a informação foi encontrada em fonte ou se é hipótese a confirmar. Nada aqui substitui parecer jurídico.

## 1. Licenças dos instrumentos

### ASRS-18 v1.1 (TDAH, autorrelato)

- **Titular:** OMS, com gestão de permissões pela equipe do Dr. Lenard Adler na NYU (portal de licenças da NYU). Fonte: página da ASRS em Harvard e portal da NYU.
- **O que diz a fonte:** o rastreio de 6 perguntas é de uso livre, inclusive comercial, com citação e aviso de copyright, sem alterações além da versão eletrônica. A lista de 18 perguntas exige pedido de permissão no portal da NYU.
- **O que seria preciso:** permissão para usar a ASRS-18 em formato eletrônico, pedida no portal da NYU.
- **Versão brasileira:** a adaptação de Mattos et al. (2006) é a que deveria entrar no catálogo. **Não verifiquei** quem detém os direitos dessa versão nem se ela está incluída na licença da NYU. Confirmar com a NYU e com os autores.

### AQ-50 (TEA, autorrelato)

- **Titular:** Autism Research Centre (ARC), Universidade de Cambridge.
- **O que diz a fonte:** download livre para pesquisa, com citação do ARC. O uso comercial não é permitido, e adaptar ou modificar o teste exige permissão do ARC.
- **O que seria preciso:** autorização escrita do ARC para o uso pretendido em formato digital. Não há preço publicado.
- **Risco:** o ARC pode negar. Nesse caso, o TEA ficaria só com o checklist de critérios, ou com outro instrumento.
- **Versão brasileira:** **não verifiquei** qual adaptação brasileira do AQ-50 está validada nem quem detém os direitos.

### Critérios do DSM-5-TR (checklists do clínico)

- **Titular:** American Psychiatric Association (APA), por meio da American Psychiatric Association Publishing.
- **O que diz a fonte:** existe licença de produto eletrônico para software e prontuário. O produto precisa agregar informação além do conteúdo do DSM, e a reprodução isolada do DSM não é permitida. O texto reproduzido deve ser fiel ao original. Não há licença genérica nem de obra derivada. O preço vem por orçamento após o pedido no formulário. Para o DSM-5, a APA limitava a concessão a 50% dos critérios do livro. **Não achei** a mesma regra para o DSM-5-TR.
- **O que seria preciso:** licença de produto eletrônico para os critérios de TDAH e TEA, com o texto oficial em português. A edição brasileira é publicada pela Artmed. **Não verifiquei** se a licença da tradução sai pela APA ou pela Artmed.
- **Situação atual do código:** só os identificadores dos critérios, sem texto (ADR 003).

### Escalas Wechsler (WAIS-III e WAIS-IV)

- **Titular:** Pearson (NCS Pearson). No Brasil, a WAIS-III foi adaptada por Nascimento (2004) e publicada pela Casa do Psicólogo.
- **O que fazemos:** só recebemos escores compostos que o clínico calculou com o material original. Nenhum item, tabela normativa ou algoritmo de conversão é reproduzido.
- **Hipótese, não verificada:** digitar escores não exige licença. O que pode exigir cuidado é o uso dos nomes "Wechsler" e "WAIS", que são marcas da Pearson, em material de divulgação.
- **Se no futuro** a plataforma calcular o GAI ou converter escores brutos, será preciso licenciar as tabelas normativas com a Pearson.

## 2. Autorizações regulatórias

### CFP e SATEPSI

- **O que diz a fonte:** a Resolução CFP 31/2022 exige que o psicólogo use apenas testes com parecer favorável no SATEPSI **para a modalidade de aplicação pretendida**. Aplicação informatizada e aplicação remota são modalidades diferentes. Para aprovar a versão digital, o SATEPSI pede estudos de equivalência entre os formatos.
- **O que seria preciso verificar:** se ASRS e AQ são classificados como teste psicológico (privativo) ou como escala de uso não privativo no SATEPSI. **Não achei essa classificação.** Se forem privativos, a versão informatizada precisa de parecer próprio, com estudo de equivalência.
- **Quem pede:** o titular do instrumento ou quem detém a adaptação brasileira, não a plataforma. Isso reforça a necessidade de parceria com os detentores das versões brasileiras.

### Anvisa

- **O que diz a fonte:** a RDC 657/2022 regula o software como dispositivo médico, e a RDC 751/2022 trata da classificação de risco. Software que só faz gestão administrativa fica de fora. Comercializar SaMD sem regularização é proibido.
- **Hipótese:** um software que sugere hipóteses diagnósticas tende a ser enquadrado como SaMD. O enquadramento exato e a classe de risco precisam de análise de especialista em regulação. A Anvisa anunciou revisão da RDC 657, então o texto pode mudar.

### LGPD

- Não é licença. Mas dado de saúde é dado pessoal sensível, e qualquer operação com dados reais exige base legal, contrato com o clínico (controlador) e medidas de segurança antes de entrar no ar.

## 3. O que não exige licença adicional

- **Software:** Quarkus (Apache 2.0), SvelteKit e Svelte (MIT), PostgreSQL (licença PostgreSQL). Uso comercial livre, respeitando os avisos de licença.
- **Fontes:** Atkinson Hyperlegible e Source Serif 4, ambas sob SIL Open Font License, que permite uso comercial.
- **Referências bibliográficas:** citar artigos não exige licença.

## 4. Ordem sugerida

1. Pedir a licença da ASRS-18 no portal da NYU e perguntar sobre a versão brasileira.
2. Escrever ao ARC sobre o uso do AQ-50. A resposta decide se o AQ pode ser usado.
3. Pedir orçamento da licença de produto eletrônico do DSM-5-TR à APA e verificar a tradução com a Artmed.
4. Consultar a lista do SATEPSI para ASRS e AQ.
5. Pedir análise regulatória sobre o enquadramento na Anvisa.
6. Só depois disso colocar no catálogo os textos das versões licenciadas. Hoje o repositório traz só marcações (ADR 003).

## Fontes

- [Adult ADHD Self-Report Scales (ASRS), Harvard](https://www.hcp.med.harvard.edu/ncs/asrs.php)
- [ASRS v1.1 18-Question Symptom Checklist, portal de licenças da NYU](https://license.tov.med.nyu.edu/product/asrs-v11-18-question-symptom-checklist)
- [ASRS v1.1 6-Question Screener, portal de licenças da NYU](https://license.tov.med.nyu.edu/product/asrs6Qscreener)
- [Downloadable tests, Autism Research Centre](https://autismresearchcentre.com/tests)
- [Adult Autism Spectrum Quotient, documentação do CamCOPS](https://camcops.readthedocs.io/en/latest/tasks/aq.html)
- [Permissions, Licensing, and Reprints, APA Publishing](https://appi.org/customer-service/permissions)
- [Resolução CFP nº 31/2022](https://www.normasbrasil.com.br/norma/resolucao-31-2022_473938.html)
- [Nota pública do CFP sobre aplicação informatizada e remota](https://site.cfp.org.br/wp-content/uploads/2026/10/SEI_3109216_Nota_Publica-1.pdf)
- [Nota orientativa do CFP sobre testes informatizados e remotos](https://site.cfp.org.br/documentos/nota-orientativa-sobre-o-uso-de-testes-psicologicos-informatizados-computadorizados-e-ou-de-aplicacao-remota-online/)
- [Perguntas e respostas da Anvisa sobre a RDC 657/2022](https://www.gov.br/anvisa/pt-br/assuntos/noticias-anvisa/2022/software-como-dispositivo-medico-perguntas-e-respostas/perguntas-respostas-rdc-657-de-2022-v1-01-09-2022.pdf/@@download/file)
- [Manual de regularização da GQUIP, Anvisa](https://www.gov.br/anvisa/pt-br/centraisdeconteudo/publicacoes/produtos-para-a-saude/manuais/manual-regularizacao-gquip)
- [Adaptação brasileira da WAIS-III, SciELO](https://www.scielo.br/j/prc/a/wdkf3mMNJRq3BShfqTMmWdc/)
