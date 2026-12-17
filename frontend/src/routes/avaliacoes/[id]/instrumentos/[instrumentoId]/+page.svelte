<script lang="ts">
	import { untrack } from 'svelte';
	import { api } from '#lib/api.ts';
	import type { Item, Respostas } from '#lib/tipos.ts';
	import type { PageProps } from './$types';

	let { data }: PageProps = $props();

	const instrumento = $derived(data.instrumento);
	// Cópia local das respostas gravadas. Depois de carregada, a tela é a dona do estado.
	let respostas = $state<Respostas>(
		untrack(() => ({ ...(data.avaliacao.aplicacoes[data.instrumento.id]?.respostas ?? {}) }))
	);
	let estado = $state<'salvo' | 'salvando' | 'pendente' | 'erro'>('salvo');
	let erro = $state<string | null>(null);
	let temporizador: ReturnType<typeof setTimeout> | undefined;

	const total = $derived(
		instrumento.tipo === 'questionario'
			? (instrumento.itens?.length ?? 0)
			: (instrumento.campos?.filter((c) => c.obrigatorio).length ?? 0)
	);
	const respondidos = $derived(
		instrumento.tipo === 'questionario'
			? Object.keys(respostas).length
			: (instrumento.campos?.filter((c) => c.obrigatorio && respostas[c.id] != null).length ?? 0)
	);

	const blocos = $derived.by(() => {
		const itens = instrumento.itens ?? [];
		if (!instrumento.secoes?.length) return [{ titulo: null as string | null, itens }];
		return instrumento.secoes.map((s) => ({
			titulo: s.titulo as string | null,
			itens: s.itens.map((n) => itens.find((i) => i.numero === n)).filter((i): i is Item => !!i)
		}));
	});

	function agendarGravacao() {
		estado = 'pendente';
		clearTimeout(temporizador);
		temporizador = setTimeout(gravar, 600);
	}

	async function gravar() {
		estado = 'salvando';
		erro = null;
		try {
			await api.registrarRespostas(data.avaliacao.id, instrumento.id, respostas);
			estado = 'salvo';
		} catch (e) {
			estado = 'erro';
			erro = (e as Error).message;
		}
	}

	function responder(numero: number, valor: number) {
		respostas[String(numero)] = valor;
		agendarGravacao();
	}

	function digitarEscore(id: string, texto: string, min: number, max: number) {
		const valor = Number(texto);
		if (texto === '') {
			delete respostas[id];
		} else if (Number.isInteger(valor) && valor >= min && valor <= max) {
			respostas[id] = valor;
		} else {
			return;
		}
		agendarGravacao();
	}

	const textoEstado = $derived(
		{ salvo: 'Respostas salvas', salvando: 'Salvando…', pendente: 'Alterações a salvar', erro: 'Não foi possível salvar' }[estado]
	);
</script>

<svelte:window
	onbeforeunload={(e) => {
		if (estado === 'pendente' || estado === 'salvando') e.preventDefault();
	}}
/>

<p class="trilha nao-imprimir">
	<a href="/avaliacoes/{data.avaliacao.id}">Voltar para {data.avaliacao.identificadorPaciente}</a>
</p>

<h1>{instrumento.nome}</h1>
<p class="instrucoes">{instrumento.instrucoes}</p>

{#if instrumento.tipo === 'questionario'}
	{#each blocos as bloco, b (b)}
		{#if bloco.titulo}<h2>{bloco.titulo}</h2>{/if}
		<ol class="itens">
			{#each bloco.itens as item (item.numero)}
				<li>
					<fieldset>
						<legend>
							<span class="numero">{item.numero}</span>
							<span>{item.texto}</span>
						</legend>
						{#if item.ajuda}<p class="dica ajuda">{item.ajuda}</p>{/if}
						<div class="opcoes" class:binaria={instrumento.opcoes?.length === 2}>
							{#each instrumento.opcoes ?? [] as opcao (opcao.valor)}
								<label class="opcao">
									<input
										type="radio"
										name="item-{item.numero}"
										value={opcao.valor}
										checked={respostas[String(item.numero)] === opcao.valor}
										onchange={() => responder(item.numero, opcao.valor)}
									/>
									<span>{opcao.rotulo}</span>
								</label>
							{/each}
						</div>
					</fieldset>
				</li>
			{/each}
		</ol>
	{/each}
{:else}
	<div class="folha escores">
		{#each instrumento.campos ?? [] as campo (campo.id)}
			<div class="escore">
				<label for="campo-{campo.id}">
					{campo.rotulo}
					{#if !campo.obrigatorio}<span class="dica">(opcional)</span>{/if}
				</label>
				<input
					id="campo-{campo.id}"
					type="number"
					inputmode="numeric"
					min={campo.min}
					max={campo.max}
					value={respostas[campo.id] ?? ''}
					oninput={(e) => digitarEscore(campo.id, e.currentTarget.value, campo.min, campo.max)}
				/>
				{#if campo.ajuda}<p class="dica">{campo.ajuda}</p>{/if}
			</div>
		{/each}
	</div>
{/if}

<p class="nota dica">{instrumento.notaTexto}</p>

<div class="barra" role="status" aria-live="polite">
	<span><strong>{respondidos}</strong> de {total} respondidos</span>
	<span class="estado {estado}">{textoEstado}</span>
	{#if estado === 'erro'}
		<button class="secundario" onclick={gravar}>Tentar de novo</button>
	{/if}
</div>
{#if erro}<p class="erro" role="alert">{erro}</p>{/if}

<style>
	.trilha {
		font-size: var(--t-1);
		margin-bottom: 0.5rem;
	}

	.instrucoes {
		font-size: var(--t1);
		line-height: 1.45;
	}

	h2 {
		margin-top: 2rem;
		font-size: var(--t1);
	}

	.itens {
		list-style: none;
		padding: 0;
		margin: 0;
	}

	.itens li {
		background: var(--folha);
		border: 1px solid var(--linha);
		border-radius: var(--raio);
		margin-bottom: 0.8rem;
	}

	fieldset {
		border: 0;
		margin: 0;
		padding: 1rem 1.1rem;
	}

	legend {
		display: flex;
		gap: 0.75rem;
		padding: 0;
		font-size: var(--t0);
		line-height: 1.45;
	}

	.numero {
		flex-shrink: 0;
		font-weight: 700;
		min-width: 1.8em;
		color: var(--tinta-suave);
		font-variant-numeric: tabular-nums;
	}

	.ajuda {
		margin: 0.3rem 0 0 2.55rem;
	}

	/* A faixa de opções imita a grade da folha de respostas: células lado a lado. */
	.opcoes {
		display: grid;
		grid-template-columns: repeat(auto-fit, minmax(6.5rem, 1fr));
		margin: 0.8rem 0 0 2.55rem;
		border: 1px solid var(--linha);
		border-radius: var(--raio);
		overflow: hidden;
	}

	.opcoes.binaria {
		grid-template-columns: repeat(2, minmax(6rem, 10rem));
		width: max-content;
	}

	/* Na grade, o marcador fica em cima e o rótulo embaixo, centralizados como na folha impressa. */
	.opcao {
		display: flex;
		flex-direction: column;
		align-items: center;
		justify-content: center;
		gap: 0.35rem;
		margin: 0;
		padding: 0.6rem 0.4rem;
		font-weight: 400;
		font-size: var(--t-1);
		line-height: 1.2;
		text-align: center;
		hyphens: auto;
		cursor: pointer;
		border-left: 1px solid var(--linha);
	}

	.opcao:first-child {
		border-left: 0;
	}

	.opcao:hover {
		background: var(--sombreado);
	}

	.opcao:has(input:checked) {
		background: var(--acao);
		color: #fff;
		font-weight: 700;
	}

	.opcao:has(input:focus-visible) {
		outline: 3px solid var(--acao);
		outline-offset: -3px;
	}

	.opcao input {
		width: auto;
		padding: 0;
		accent-color: #fff;
		margin: 0;
		flex-shrink: 0;
	}

	.escores {
		display: grid;
		gap: 1.2rem;
	}

	.escore input {
		width: 8rem;
	}

	.escore .dica {
		margin: 0.3rem 0 0;
	}

	.nota {
		margin-top: 2rem;
	}

	.barra {
		position: sticky;
		bottom: 0;
		display: flex;
		align-items: center;
		gap: 1.5rem;
		flex-wrap: wrap;
		margin: 2rem -1rem 0;
		padding: 0.8rem 1rem;
		background: var(--folha);
		border-top: 1px solid var(--linha);
	}

	.estado {
		color: var(--tinta-suave);
		font-size: var(--t-1);
	}

	.estado.erro {
		color: var(--erro);
		font-weight: 700;
		border: 0;
		background: none;
		padding: 0;
	}

	@media (max-width: 34rem) {
		.opcoes,
		.opcoes.binaria {
			grid-template-columns: 1fr;
			width: auto;
			margin-left: 0;
		}

		.opcao {
			flex-direction: row;
			justify-content: flex-start;
			text-align: left;
			gap: 0.6rem;
			padding: 0.7rem 0.8rem;
			border-left: 0;
			border-top: 1px solid var(--linha);
		}

		.opcao:first-child {
			border-top: 0;
		}

		.ajuda {
			margin-left: 0;
		}
	}
</style>
