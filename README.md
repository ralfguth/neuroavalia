# NeuroAvalia

![Ilustração: médica com prancheta ao lado de um monitor com a curva normal e de um relatório](docs/imagens/capa.svg)

Sistema de demonstração que modela o apoio a neuropsicólogos na avaliação de adultos para TDAH, TEA e altas habilidades (AH). No fluxo demonstrado, o clínico registra as respostas de instrumentos padronizados, o sistema corrige cada um pelos critérios publicados e cruza os resultados para levantar hipóteses, inclusive de condições associadas, como a dupla excepcionalidade.

O resultado é apoio à decisão clínica. Não é diagnóstico.

> **Projeto de portfólio.** Mostra arquitetura hexagonal em Java com Quarkus e uma interface em SvelteKit. Não tem validação clínica e não deve ser usado na avaliação de pacientes. O texto dos itens dos instrumentos não está incluído, porque é protegido por direito autoral (veja abaixo).

## Fluxo demonstrado

- Cadastra avaliações com dado mínimo do paciente (código interno, data de nascimento opcional).
- Registra as respostas de cada instrumento. Os de autorrelato foram pensados para o paciente responder na própria tela, e as respostas são gravadas a cada alteração.
- Corrige cada instrumento pelo ponto de corte publicado.
- Gera um relatório com hipóteses por condição, condições associadas, pontos de atenção e as referências de cada conclusão. O relatório pode ser impresso ou salvo em PDF.

| Instrumento | Quem responde | Uso no pré-diagnóstico |
|---|---|---|
| ASRS-18 v1.1 | Paciente | Rastreio de TDAH (Parte A, 4 ou mais itens sombreados) |
| AQ-50 | Paciente | Rastreio de TEA (26 ou mais em amostra clínica, 32 ou mais faixa elevada) |
| Critérios DSM-5-TR de TDAH | Clínico | Critérios A a E, apresentação |
| Critérios DSM-5-TR de TEA | Clínico | Critérios A a E |
| Escores Wechsler (WAIS) | Clínico | Critério psicométrico de AH e discrepância entre índices |

As regras de cruzamento estão em [docs/metodo-prediagnostico.md](docs/metodo-prediagnostico.md).

### Telas

O relatório de um caso fictício reúne as hipóteses por condição, as combinações possíveis e os pontos de atenção. Cada frase cita a referência que a sustenta.

![Relatório com hipóteses por condição, condições associadas e pontos de atenção](docs/imagens/relatorio.png)

Os escores da escala Wechsler aparecem na curva normal, com a linha de 130 e a discrepância entre índices.

![Curva normal com os índices da escala Wechsler](docs/imagens/wechsler.png)

O questionário grava cada resposta assim que ela é marcada. No celular, as opções ficam empilhadas.

<p>
  <img src="docs/imagens/questionario.png" alt="Questionário no computador" width="68%">
  <img src="docs/imagens/celular.png" alt="Questionário no celular" width="28%">
</p>

## Por que os itens dos instrumentos não aparecem

ASRS-18, AQ-50 e os critérios do DSM-5-TR são protegidos por direito autoral. Os titulares são a OMS (com permissões pela NYU), o Autism Research Centre da Universidade de Cambridge e a American Psychiatric Association. Uma tradução ou paráfrase do texto deles é obra derivada e não pode ser publicada sem autorização.

Por isso, neste repositório:

- os itens da ASRS e do AQ aparecem como "Item 1", "Item 2" e assim por diante;
- os critérios do DSM aparecem só pelo identificador, como "Critério A1, sintoma 3";
- da escala Wechsler, o sistema só recebe os escores compostos que o clínico calculou com o material original.

O que fica é a estrutura de cada instrumento e as regras de correção, que são métodos publicados nos artigos citados. No entendimento do autor, métodos não são protegidos por direito autoral (Lei 9.610/98, artigo 8º). Isto não é parecer jurídico. Com isso, o sistema roda por inteiro e a lógica pode ser conferida, mas ele não serve para aplicar os instrumentos.

A decisão está na [ADR 003](docs/adr/003-conteudo-licenciado-fora-do-repositorio.md). As licenças necessárias para uso real estão em [docs/licencas.md](docs/licencas.md).

## Arquitetura

Backend em Java 21 e Quarkus, com arquitetura hexagonal dividida por contexto de domínio. Frontend em SvelteKit e TypeScript, como aplicação de página única. Banco PostgreSQL.

![Diagrama: interface SvelteKit chamando por REST os contextos instrumento, avaliacao e prediagnostico, ligados por fachadas ACL, com PostgreSQL atrás da avaliação](docs/imagens/arquitetura.svg)

```
backend/src/main/java/br/com/neuroavalia/
├── instrumento/     Catálogo dos instrumentos e correção de cada um
├── avaliacao/       Paciente, aplicações e respostas
├── prediagnostico/  Cruzamento dos resultados e relatório
└── shared/          Caso de uso, exceções, referências bibliográficas
```

Cada contexto tem `core/domain`, `core/application` (portas e casos de uso) e `adapter` (`in`, `out` e `wiring`). Os contextos só conversam por fachadas ACL. As decisões estão em [docs/adr](docs/adr).

## Como rodar

Pré-requisitos: Java 21, Docker e Node 24 (o `frontend/.nvmrc` fixa a versão).

1. Suba o banco.
   ```bash
   docker compose up -d
   ```
   Confira com `docker compose ps`. O serviço `postgres` deve aparecer como `healthy`.

2. Suba a API.
   ```bash
   cd backend
   ./mvnw quarkus:dev
   ```
   Em modo dev, o Quarkus sobe o próprio PostgreSQL pelo Dev Services, e o passo 1 é dispensável. Para usar o banco do Compose, gere o pacote e rode em perfil de produção:
   ```bash
   ./mvnw package -DskipTests
   DB_USER=neuroavalia DB_PASSWORD=neuroavalia java -jar target/quarkus-app/quarkus-run.jar
   ```
   Confira em http://localhost:8080/q/health/ready. A documentação da API fica em http://localhost:8080/q/swagger-ui.

3. Suba a interface.
   ```bash
   cd frontend
   nvm use
   npm install
   npm run dev
   ```
   Abra http://localhost:5173. Em desenvolvimento, o Vite repassa `/api` para a porta 8080.

Variáveis de produção da API: `DB_URL`, `DB_USER`, `DB_PASSWORD` (obrigatórias) e `CORS_ORIGINS`. A senha do Compose serve só para desenvolvimento local. Da interface: `VITE_API_URL`.

## Testes

```bash
cd backend && ./mvnw test
```

Os testes de correção e do motor rodam sem banco. Os testes REST sobem PostgreSQL pelo Dev Services e precisam do Docker.

```bash
cd frontend && npm run check
```

## Pendências antes de uso real

- Licenças e textos das versões brasileiras validadas dos instrumentos ([docs/licencas.md](docs/licencas.md)).
- Autenticação e separação de dados por clínico. Hoje a API é aberta.
- Adequação à LGPD para dado de saúde: base legal, criptografia, registro de acesso, termo com o clínico.
- Revisão de cada regra do método por um neuropsicólogo e conferência das referências ainda não verificadas (lista em [docs/metodo-prediagnostico.md](docs/metodo-prediagnostico.md)).
- Enquadramento regulatório na Anvisa e no CFP (ver [docs/licencas.md](docs/licencas.md)).

## Licença

Código sob a [licença MIT](LICENSE). A licença cobre só o código deste repositório. Ela não dá nenhum direito sobre os instrumentos citados, que pertencem aos seus titulares.

A médica da ilustração de capa vem do [unDraw](https://undraw.co), com a cor ajustada, e segue a [licença do unDraw](https://undraw.co/license).
