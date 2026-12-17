<script lang="ts">
	import { goto } from '$app/navigation';
	import { api, formatarData } from '#lib/api.ts';
	import type { InstrumentoResumo } from '#lib/tipos.ts';
	import type { PageProps } from './$types';

	let { data }: PageProps = $props();
	let erro = $state<string | null>(null);

	const grupos = $derived([
		{ titulo: 'Autorrelato do paciente', itens: data.instrumentos.filter((i) => i.respondente === 'paciente') },
		{ titulo: 'Registro do clínico', itens: data.instrumentos.filter((i) => i.respondente === 'clinico') }
	]);

	function andamento(i: InstrumentoResumo) {
		const r = data.relatorio.resultados.find((x) => x.instrumentoId === i.id);
		if (!r) return { texto: 'Não iniciado', classe: '' };
		if (r.completo) return { texto: 'Concluído', classe: 'concluido' };
		return { texto: `${r.respondidos} de ${r.total}`, classe: 'parcial' };
	}

	async function remover() {
		if (!confirm(`Apagar a avaliação de ${data.avaliacao.identificadorPaciente}? As respostas serão perdidas.`)) return;
		try {
			await api.removerAvaliacao(data.avaliacao.id);
			await goto('/');
		} catch (e) {
			erro = (e as Error).message;
		}
	}
</script>

<p class="trilha"><a href="/">Avaliações</a></p>

<h1>{data.avaliacao.identificadorPaciente}</h1>
{#if data.avaliacao.dataNascimento}
	<p class="dica">Nascimento em {formatarData(data.avaliacao.dataNascimento)}</p>
{/if}
{#if data.avaliacao.observacoes}
	<p>{data.avaliacao.observacoes}</p>
{/if}

<a class="botao" href="/avaliacoes/{data.avaliacao.id}/relatorio">Ver relatório</a>

{#each grupos as grupo (grupo.titulo)}
	<h2>{grupo.titulo}</h2>
	<ul class="instrumentos">
		{#each grupo.itens as i (i.id)}
			{@const a = andamento(i)}
			<li>
				<a href="/avaliacoes/{data.avaliacao.id}/instrumentos/{i.id}">
					<span class="nome">{i.nome}</span>
					<span class="andamento {a.classe}">{a.texto}</span>
				</a>
			</li>
		{/each}
	</ul>
{/each}

<div class="rodape nao-imprimir">
	{#if erro}<p class="erro" role="alert">{erro}</p>{/if}
	<button class="perigo" onclick={remover}>Apagar avaliação</button>
</div>

<style>
	.trilha {
		margin-bottom: 0.5rem;
		font-size: var(--t-1);
	}

	h1 {
		margin-bottom: 0.2em;
	}

	h2 {
		margin-top: 2.2rem;
		font-size: var(--t1);
	}

	.instrumentos {
		list-style: none;
		padding: 0;
		margin: 0;
		border: 1px solid var(--linha);
		border-radius: var(--raio);
		background: var(--folha);
	}

	.instrumentos li + li {
		border-top: 1px solid var(--linha);
	}

	.instrumentos a {
		display: flex;
		justify-content: space-between;
		align-items: center;
		gap: 1rem;
		padding: 0.8rem 1rem;
		color: var(--tinta);
		text-decoration: none;
	}

	.instrumentos a:hover {
		background: var(--sombreado);
	}

	.andamento {
		flex-shrink: 0;
		font-size: var(--t-1);
		color: var(--tinta-suave);
	}

	.andamento.parcial {
		color: var(--indicio);
		font-weight: 700;
	}

	.andamento.concluido {
		color: var(--acao);
		font-weight: 700;
	}

	.rodape {
		margin-top: 3rem;
		padding-top: 1rem;
		border-top: 1px solid var(--linha);
	}
</style>
