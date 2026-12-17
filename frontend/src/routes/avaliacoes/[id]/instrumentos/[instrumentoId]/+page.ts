import { api } from '#lib/api.ts';
import type { PageLoad } from './$types';

export const load: PageLoad = async ({ fetch, params }) => {
	const [avaliacao, instrumento] = await Promise.all([
		api.avaliacao(params.id, fetch),
		api.instrumento(params.instrumentoId, fetch)
	]);
	return { avaliacao, instrumento };
};
