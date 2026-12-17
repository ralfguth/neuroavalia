import { api } from '#lib/api.ts';
import type { PageLoad } from './$types';

export const load: PageLoad = async ({ fetch, params }) => {
	const [avaliacao, instrumentos, relatorio] = await Promise.all([
		api.avaliacao(params.id, fetch),
		api.instrumentos(fetch),
		api.relatorio(params.id, fetch)
	]);
	return { avaliacao, instrumentos, relatorio };
};
