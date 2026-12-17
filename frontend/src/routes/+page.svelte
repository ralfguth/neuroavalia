<script lang="ts">
	import { goto } from '$app/navigation';
	import { api, formatarData, formatarDataHora } from '#lib/api.ts';
	import type { PageProps } from './$types';

	let { data }: PageProps = $props();

	let identificador = $state('');
	let nascimento = $state('');
	let observacoes = $state('');
	let erro = $state<string | null>(null);
	let enviando = $state(false);

	async function criar(evento: SubmitEvent) {
		evento.preventDefault();
		erro = null;
		enviando = true;
		try {
			const nova = await api.criarAvaliacao({
				identificadorPaciente: identificador,
				dataNascimento: nascimento || null,
				observacoes: observacoes || null
			});
			await goto(`/avaliacoes/${nova.id}`);
		} catch (e) {
			erro = (e as Error).message;
		} finally {
			enviando = false;
		}
	}
</script>

<h1>Avaliações</h1>

{#if data.erro}
	<p class="erro" role="alert">{data.erro}</p>
{/if}

{#if data.avaliacoes.length > 0}
	<table>
		<thead>
			<tr>
				<th scope="col">Paciente</th>
				<th scope="col">Nascimento</th>
				<th scope="col">Instrumentos</th>
				<th scope="col">Última alteração</th>
			</tr>
		</thead>
		<tbody>
			{#each data.avaliacoes as a (a.id)}
				<tr>
					<td><a href="/avaliacoes/{a.id}">{a.identificadorPaciente}</a></td>
					<td>{formatarData(a.dataNascimento)}</td>
					<td>{Object.keys(a.aplicacoes).length}</td>
					<td>{formatarDataHora(a.atualizadaEm)}</td>
				</tr>
			{/each}
		</tbody>
	</table>
{:else if !data.erro}
	<p>Nenhuma avaliação ainda. Cadastre a primeira abaixo.</p>
{/if}

<section class="folha nova">
	<h2>Nova avaliação</h2>
	<form onsubmit={criar}>
		<div class="campo">
			<label for="identificador">Identificador do paciente</label>
			<input id="identificador" bind:value={identificador} required maxlength="100" aria-describedby="id-dica" />
			<p id="id-dica" class="dica">Use o código interno do consultório, não o nome. Assim o sistema guarda o mínimo de dado pessoal.</p>
		</div>
		<div class="campo">
			<label for="nascimento">Data de nascimento <span class="dica">(opcional)</span></label>
			<input id="nascimento" type="date" bind:value={nascimento} />
			<p class="dica">Os instrumentos disponíveis são para adultos, a partir de 18 anos.</p>
		</div>
		<div class="campo">
			<label for="observacoes">Observações <span class="dica">(opcional)</span></label>
			<textarea id="observacoes" rows="3" bind:value={observacoes}></textarea>
		</div>
		{#if erro}
			<p class="erro" role="alert">{erro}</p>
		{/if}
		<button type="submit" disabled={enviando}>Criar avaliação</button>
	</form>
</section>

<style>
	table {
		width: 100%;
		border-collapse: collapse;
		margin-bottom: 2.5rem;
		background: var(--folha);
		border: 1px solid var(--linha);
	}

	th,
	td {
		text-align: left;
		padding: 0.6rem 0.8rem;
		border-bottom: 1px solid var(--linha);
	}

	th {
		font-size: var(--t-1);
		color: var(--tinta-suave);
		background: var(--sombreado);
	}

	.nova {
		margin-top: 1rem;
	}

	.campo {
		margin-bottom: 1.1rem;
	}

	.campo .dica {
		margin: 0.3rem 0 0;
	}

	input[type='date'] {
		width: auto;
	}

	@media (max-width: 34rem) {
		th:nth-child(2),
		td:nth-child(2),
		th:nth-child(4),
		td:nth-child(4) {
			display: none;
		}
	}
</style>
