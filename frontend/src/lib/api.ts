import type { Avaliacao, Instrumento, InstrumentoResumo, Relatorio, Respostas } from './tipos.ts';

/** Endereço da API. Em desenvolvimento fica vazio e o Vite faz o proxy de /api. */
const BASE = import.meta.env.VITE_API_URL ?? '';

type Fetch = typeof fetch;

async function chamar<T>(f: Fetch, caminho: string, init?: RequestInit): Promise<T> {
	let resposta: Response;
	try {
		resposta = await f(BASE + caminho, {
			...init,
			headers: { 'Content-Type': 'application/json', ...init?.headers }
		});
	} catch {
		throw new Error('Não foi possível falar com o servidor. Confira se a API está no ar.');
	}
	if (!resposta.ok) {
		const corpo = await resposta.json().catch(() => null);
		throw new Error(corpo?.mensagem ?? `O servidor respondeu ${resposta.status}.`);
	}
	return resposta.status === 204 ? (undefined as T) : resposta.json();
}

export const api = {
	instrumentos: (f: Fetch = fetch) => chamar<InstrumentoResumo[]>(f, '/api/v1/instrumentos'),
	instrumento: (id: string, f: Fetch = fetch) => chamar<Instrumento>(f, `/api/v1/instrumentos/${id}`),
	avaliacoes: (f: Fetch = fetch) => chamar<Avaliacao[]>(f, '/api/v1/avaliacoes'),
	avaliacao: (id: string, f: Fetch = fetch) => chamar<Avaliacao>(f, `/api/v1/avaliacoes/${id}`),
	criarAvaliacao: (dados: { identificadorPaciente: string; dataNascimento: string | null; observacoes: string | null }) =>
		chamar<Avaliacao>(fetch, '/api/v1/avaliacoes', { method: 'POST', body: JSON.stringify(dados) }),
	removerAvaliacao: (id: string) => chamar<void>(fetch, `/api/v1/avaliacoes/${id}`, { method: 'DELETE' }),
	registrarRespostas: (id: string, instrumentoId: string, respostas: Respostas) =>
		chamar<Avaliacao>(fetch, `/api/v1/avaliacoes/${id}/aplicacoes/${instrumentoId}`, {
			method: 'PUT',
			body: JSON.stringify({ respostas })
		}),
	relatorio: (id: string, f: Fetch = fetch) => chamar<Relatorio>(f, `/api/v1/relatorios/${id}`)
};

export function formatarData(iso: string | null): string {
	if (!iso) return '';
	const d = iso.length === 10 ? new Date(iso + 'T12:00:00') : new Date(iso);
	return d.toLocaleDateString('pt-BR');
}

export function formatarDataHora(iso: string): string {
	return new Date(iso).toLocaleString('pt-BR', { dateStyle: 'short', timeStyle: 'short' });
}
