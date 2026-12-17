<script lang="ts">
	import CurvaNormal from '#lib/componentes/CurvaNormal.svelte';
	import { formatarData, formatarDataHora } from '#lib/api.ts';
	import type { Condicao, Grau, Referencia, ResultadoInstrumento } from '#lib/tipos.ts';
	import type { PageProps } from './$types';

	let { data }: PageProps = $props();
	const r = $derived(data.relatorio);
	const pd = $derived(r.prediagnostico);

	const numero = $derived(new Map(r.referencias.map((ref, i) => [ref.codigo, i + 1])));
	const citar = (ref: Referencia | null) => (ref ? numero.get(ref.codigo) : undefined);

	const rotuloGrau: Record<Grau, string> = {
		SEM_DADOS: 'Sem dados',
		SEM_INDICIOS: 'Sem indícios',
		INDICIOS: 'Indícios',
		COMPATIVEL: 'Compatível'
	};
	const nomeCondicao = (c: Condicao) => pd.hipoteses[c].rotulo;
	const ordem: Condicao[] = ['TDAH', 'TEA', 'AH'];

	function marcasWechsler(res: ResultadoInstrumento) {
		const marcas = res.subescalas.map((s) => ({ rotulo: s.rotulo, valor: s.pontos, destaque: false }));
		if (res.pontuacao) marcas.push({ rotulo: 'QIT', valor: res.pontuacao.pontos, destaque: true });
		return marcas;
	}
</script>

<div class="acoes nao-imprimir">
	<a href="/avaliacoes/{r.avaliacaoId}">Voltar para a avaliação</a>
	<button class="secundario" onclick={() => window.print()}>Imprimir ou salvar em PDF</button>
</div>

<article class="documento">
	<header>
		<h1>Relatório de avaliação</h1>
		<dl class="meta">
			<div><dt>Paciente</dt><dd>{r.identificadorPaciente}</dd></div>
			{#if r.dataNascimento}<div><dt>Nascimento</dt><dd>{formatarData(r.dataNascimento)}</dd></div>{/if}
			<div><dt>Gerado em</dt><dd>{formatarDataHora(r.geradoEm)}</dd></div>
		</dl>
		<p class="aviso">{r.aviso}</p>
	</header>

	<section>
		<h2>Hipóteses por condição</h2>
		{#each ordem as c (c)}
			{@const h = pd.hipoteses[c]}
			<div class="hipotese">
				<div class="cabeca">
					<h3>{h.rotulo}</h3>
					<span class="grau {h.grau}">{rotuloGrau[h.grau]}</span>
				</div>
				{#if h.evidencias.length}
					<ul>
						{#each h.evidencias as e, i (i)}
							<li><strong>{e.instrumento}.</strong> {e.texto} <sup>[{citar(e.referencia)}]</sup></li>
						{/each}
					</ul>
				{:else}
					<p class="dica">Nenhum instrumento desta condição foi concluído.</p>
				{/if}
			</div>
		{/each}
	</section>

	{#if pd.combinacoes.length}
		<section>
			<h2>Condições associadas</h2>
			{#each pd.combinacoes as comb, i (i)}
				<div class="combinacao">
					<h3>
						{comb.condicoes.map(nomeCondicao).join(' + ')}
						<span class="grau {comb.compativel ? 'COMPATIVEL' : 'INDICIOS'}">
							{comb.compativel ? 'Compatível' : 'Hipótese a investigar'}
						</span>
					</h3>
					<p>{comb.texto} <sup>[{comb.referencias.map(citar).join(', ')}]</sup></p>
				</div>
			{/each}
		</section>
	{/if}

	{#if pd.alertas.length}
		<section>
			<h2>Pontos de atenção</h2>
			<ul class="alertas">
				{#each pd.alertas as a (a.tipo)}
					<li>{a.texto} <sup>[{a.referencias.map(citar).join(', ')}]</sup></li>
				{/each}
			</ul>
		</section>
	{/if}

	<section>
		<h2>Resultados dos instrumentos</h2>
		{#if r.resultados.length === 0}
			<p>Nenhum instrumento foi aplicado ainda.</p>
		{/if}
		{#each r.resultados as res (res.instrumentoId)}
			<div class="resultado">
				<h3>{res.nome}</h3>
				{#if !res.completo}
					<p class="incompleto">Incompleto, com {res.respondidos} de {res.total} respondidos. Não entra nas hipóteses{res.instrumentoId === 'asrs18' ? ', salvo a Parte A completa' : ''}.</p>
				{/if}
				{#if res.instrumentoId === 'wechsler' && res.completo}
					<CurvaNormal marcas={marcasWechsler(res)} />
				{:else if res.pontuacao || res.subescalas.length}
					<table>
						<tbody>
							{#if res.pontuacao}
								<tr class="total"><th scope="row">{res.pontuacao.rotulo}</th><td>{res.pontuacao.pontos}</td><td class="dica">de {res.pontuacao.maximo}</td></tr>
							{/if}
							{#each res.subescalas as s (s.id)}
								<tr><th scope="row">{s.rotulo}</th><td>{s.pontos}</td><td class="dica">de {s.maximo}</td></tr>
							{/each}
						</tbody>
					</table>
				{/if}
				{#each res.interpretacoes as f, i (i)}
					<p>{f.texto} {#if f.referencia}<sup>[{citar(f.referencia)}]</sup>{/if}</p>
				{/each}
				<p class="dica">{res.notaTexto}</p>
			</div>
		{/each}
	</section>

	{#if r.referencias.length}
		<section class="referencias">
			<h2>Referências</h2>
			<ol>
				{#each r.referencias as ref (ref.codigo)}
					<li>{ref.citacao}</li>
				{/each}
			</ol>
		</section>
	{/if}
</article>

<style>
	.acoes {
		display: flex;
		justify-content: space-between;
		align-items: center;
		gap: 1rem;
		margin-bottom: 1.5rem;
		font-size: var(--t-1);
	}

	.documento {
		background: var(--folha);
		border: 1px solid var(--linha);
		padding: 2.5rem 2.5rem 3rem;
		font-family: var(--fonte-doc);
		line-height: 1.6;
	}

	.documento h1,
	.documento h2,
	.documento h3 {
		font-family: var(--fonte-doc);
		font-weight: 600;
	}

	.documento h2 {
		margin-top: 2.4rem;
		padding-bottom: 0.3rem;
		border-bottom: 1px solid var(--linha);
	}

	.meta {
		display: flex;
		flex-wrap: wrap;
		gap: 0.4rem 2rem;
		margin: 0 0 1.2rem;
		font-family: var(--fonte-ui);
	}

	.meta dt {
		font-size: var(--t-1);
		color: var(--tinta-suave);
	}

	.meta dd {
		margin: 0;
		font-weight: 700;
	}

	.aviso {
		font-family: var(--fonte-ui);
		font-size: var(--t-1);
		background: var(--sombreado);
		padding: 0.8rem 1rem;
		max-width: none;
	}

	.hipotese {
		padding: 0.9rem 0;
	}

	.hipotese + .hipotese {
		border-top: 1px dotted var(--linha);
	}

	.cabeca {
		display: flex;
		align-items: baseline;
		gap: 1rem;
	}

	.cabeca h3 {
		margin: 0;
	}

	.hipotese ul {
		margin: 0.5rem 0 0;
		padding-left: 1.2rem;
	}

	.grau {
		font-family: var(--fonte-ui);
		font-size: var(--t-1);
		font-weight: 700;
		padding: 0.1em 0.6em;
		border-radius: 1em;
		white-space: nowrap;
		color: var(--tinta-suave);
		border: 1px solid var(--linha);
	}

	.grau.INDICIOS {
		color: var(--indicio);
		background: var(--indicio-fundo);
		border-color: transparent;
	}

	.grau.COMPATIVEL {
		color: var(--compativel);
		background: var(--compativel-fundo);
		border-color: transparent;
	}

	.combinacao h3 {
		display: flex;
		gap: 1rem;
		align-items: baseline;
		flex-wrap: wrap;
	}

	.alertas li {
		margin-bottom: 0.7rem;
		padding-left: 0.3rem;
	}

	.alertas li::marker {
		color: var(--indicio);
	}

	.resultado {
		margin-top: 1.6rem;
	}

	.incompleto {
		color: var(--indicio);
		font-family: var(--fonte-ui);
		font-size: var(--t-1);
	}

	table {
		border-collapse: collapse;
		margin: 0.5rem 0 1rem;
		font-family: var(--fonte-ui);
		font-variant-numeric: tabular-nums;
	}

	th,
	td {
		text-align: left;
		padding: 0.25rem 1.2rem 0.25rem 0;
		border-bottom: 1px solid var(--sombreado);
		font-weight: 400;
	}

	td:nth-child(2) {
		text-align: right;
		font-weight: 700;
	}

	tr.total th,
	tr.total td {
		border-bottom: 1px solid var(--tinta-suave);
		font-weight: 700;
	}

	sup {
		font-family: var(--fonte-ui);
		font-size: 0.7em;
		color: var(--tinta-suave);
	}

	.referencias li {
		font-size: var(--t-1);
		margin-bottom: 0.5rem;
	}

	@media (max-width: 34rem) {
		.documento {
			padding: 1.2rem;
		}
	}

	@media print {
		.documento {
			border: 0;
			padding: 0;
		}

		.resultado,
		.hipotese {
			break-inside: avoid;
		}
	}
</style>
