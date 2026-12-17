<script lang="ts">
	/**
	 * Escores compostos (média 100, DP 15) sobre a curva normal.
	 * Mostra as faixas de desvio padrão e a linha de 130, corte psicométrico de AH.
	 */
	interface Marca {
		rotulo: string;
		valor: number;
		destaque?: boolean;
	}

	let { marcas, corte = 130 }: { marcas: Marca[]; corte?: number } = $props();

	const L = 640;
	const A = 220;
	const MIN = 40;
	const MAX = 160;
	const BASE = 150;
	const ALTURA_CURVA = 120;

	const x = (v: number) => ((v - MIN) / (MAX - MIN)) * L;
	const densidade = (v: number) => Math.exp(-0.5 * ((v - 100) / 15) ** 2);
	const y = (v: number) => BASE - densidade(v) * ALTURA_CURVA;

	const caminho = $derived.by(() => {
		const pontos: string[] = [];
		for (let v = MIN; v <= MAX; v += 1) pontos.push(`${x(v).toFixed(1)},${y(v).toFixed(1)}`);
		return `M${x(MIN)},${BASE} L${pontos.join(' L')} L${x(MAX)},${BASE} Z`;
	});

	function faixa(de: number, ate: number) {
		const pontos: string[] = [];
		for (let v = de; v <= ate; v += 1) pontos.push(`${x(v).toFixed(1)},${y(v).toFixed(1)}`);
		return `M${x(de)},${BASE} L${pontos.join(' L')} L${x(ate)},${BASE} Z`;
	}

	// Rótulos em linhas alternadas quando os valores ficam próximos.
	const ordenadas = $derived.by(() => {
		const lista = [...marcas].sort((a, b) => a.valor - b.valor);
		let ultimoX = -Infinity;
		let linha = 0;
		return lista.map((m) => {
			const px = x(Math.min(MAX, Math.max(MIN, m.valor)));
			linha = px - ultimoX < 46 ? (linha + 1) % 3 : 0;
			ultimoX = px;
			return { ...m, px, linha };
		});
	});

	const descricao = $derived(marcas.map((m) => `${m.rotulo} ${m.valor}`).join(', '));
</script>

<figure>
	<svg viewBox="0 0 {L} {A}" role="img" aria-label="Escores na curva normal: {descricao}. Corte de AH em {corte}.">
		<path d={caminho} class="curva" />
		<path d={faixa(85, 115)} class="faixa-media" />
		{#each [55, 70, 85, 100, 115, 130, 145] as v (v)}
			<line x1={x(v)} x2={x(v)} y1={BASE} y2={BASE + 5} class="tique" />
			<text x={x(v)} y={BASE + 18} class="escala">{v}</text>
		{/each}
		<line x1={x(corte)} x2={x(corte)} y1={18} y2={BASE} class="corte" />
		<text x={x(corte) + 6} y={28} class="corte-texto">{corte}, 2 DP</text>
		<line x1="0" x2={L} y1={BASE} y2={BASE} class="eixo" />
		{#each ordenadas as m (m.rotulo)}
			<circle cx={m.px} cy={BASE} r="5.5" class="ponto" class:destaque={m.destaque} />
			<line x1={m.px} x2={m.px} y1={BASE + 6} y2={BASE + 26 + m.linha * 15} class="guia" />
			<text x={m.px} y={BASE + 38 + m.linha * 15} class="marca" class:destaque={m.destaque}>{m.rotulo} {m.valor}</text>
		{/each}
	</svg>
	<figcaption class="dica">Média 100, desvio padrão 15. A faixa escura vai de 85 a 115 (±1 DP).</figcaption>
</figure>

<style>
	figure {
		margin: 1rem 0;
	}

	svg {
		width: 100%;
		height: auto;
		display: block;
		font-family: var(--fonte-ui);
	}

	.curva {
		fill: var(--sombreado);
	}

	.faixa-media {
		fill: #c3d3d9;
	}

	.eixo,
	.tique {
		stroke: var(--tinta-suave);
		stroke-width: 1;
	}

	.escala {
		font-size: 12px;
		fill: var(--tinta-suave);
		text-anchor: middle;
	}

	.corte {
		stroke: var(--compativel);
		stroke-width: 1.5;
		stroke-dasharray: 5 4;
	}

	.corte-texto {
		font-size: 12px;
		fill: var(--compativel);
		font-weight: 700;
	}

	.ponto {
		fill: var(--tinta);
		stroke: #fff;
		stroke-width: 2;
	}

	.ponto.destaque {
		fill: var(--compativel);
	}

	.guia {
		stroke: var(--linha);
	}

	.marca {
		font-size: 12.5px;
		fill: var(--tinta);
		text-anchor: middle;
	}

	.marca.destaque {
		font-weight: 700;
		fill: var(--compativel);
	}
</style>
