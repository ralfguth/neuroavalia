<script lang="ts">
	import '@fontsource/atkinson-hyperlegible/400.css';
	import '@fontsource/atkinson-hyperlegible/700.css';
	import '@fontsource/source-serif-4/400.css';
	import '@fontsource/source-serif-4/600.css';
	import '#lib/estilo.css';
	import favicon from '#lib/assets/favicon.svg';
	import type { LayoutProps } from './$types';

	let { children }: LayoutProps = $props();
</script>

<svelte:head>
	<link rel="icon" href={favicon} />
	<title>NeuroAvalia</title>
</svelte:head>

<header class="nao-imprimir">
	<a href="/" class="marca">NeuroAvalia</a>
	<span class="dica">Apoio à avaliação de TDAH, TEA e altas habilidades em adultos</span>
</header>

<main>
	{@render children()}
</main>

<style>
	header {
		display: flex;
		align-items: baseline;
		gap: 1rem;
		flex-wrap: wrap;
		padding: 0.9rem max(1rem, calc((100vw - var(--largura)) / 2));
		border-bottom: 1px solid var(--linha);
		background: var(--folha);
	}

	.marca {
		font-weight: 700;
		font-size: var(--t1);
		color: var(--tinta);
		text-decoration: none;
	}

	main {
		max-width: var(--largura);
		margin: 0 auto;
		padding: 2rem 1rem 4rem;
	}
</style>
