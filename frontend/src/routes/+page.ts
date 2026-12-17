import { api } from '#lib/api.ts';
import type { PageLoad } from './$types';

export const load: PageLoad = async ({ fetch }) => {
	try {
		return { avaliacoes: await api.avaliacoes(fetch), erro: null };
	} catch (e) {
		return { avaliacoes: [], erro: (e as Error).message };
	}
};
