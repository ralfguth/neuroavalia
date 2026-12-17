export interface Referencia {
	codigo: string;
	citacao: string;
}

export interface OpcaoResposta {
	valor: number;
	rotulo: string;
}

export interface Item {
	numero: number;
	texto: string;
	ajuda: string | null;
}

export interface Secao {
	titulo: string;
	itens: number[];
}

export interface CampoEscore {
	id: string;
	rotulo: string;
	min: number;
	max: number;
	obrigatorio: boolean;
	ajuda: string | null;
}

export type Respondente = 'paciente' | 'clinico';

export interface InstrumentoResumo {
	id: string;
	nome: string;
	sigla: string;
	respondente: Respondente;
}

export interface Instrumento extends InstrumentoResumo {
	tipo: 'questionario' | 'escores';
	instrucoes: string;
	opcoes: OpcaoResposta[] | null;
	itens: Item[] | null;
	secoes: Secao[] | null;
	campos: CampoEscore[] | null;
	referencias: Referencia[];
	notaTexto: string;
}

export type Respostas = Record<string, number>;

export interface Avaliacao {
	id: string;
	identificadorPaciente: string;
	dataNascimento: string | null;
	observacoes: string | null;
	criadaEm: string;
	atualizadaEm: string;
	aplicacoes: Record<string, { respostas: Respostas; atualizadaEm: string }>;
}

export interface Pontos {
	id: string;
	rotulo: string;
	pontos: number;
	maximo: number;
}

export interface Frase {
	texto: string;
	referencia: Referencia | null;
}

export interface ResultadoInstrumento {
	instrumentoId: string;
	nome: string;
	sigla: string;
	completo: boolean;
	respondidos: number;
	total: number;
	pontuacao: Pontos | null;
	subescalas: Pontos[];
	interpretacoes: Frase[];
	notaTexto: string;
}

export type Grau = 'SEM_DADOS' | 'SEM_INDICIOS' | 'INDICIOS' | 'COMPATIVEL';
export type Condicao = 'TDAH' | 'TEA' | 'AH';

export interface Relatorio {
	avaliacaoId: string;
	identificadorPaciente: string;
	dataNascimento: string | null;
	geradoEm: string;
	aviso: string;
	resultados: ResultadoInstrumento[];
	prediagnostico: {
		hipoteses: Record<Condicao, { rotulo: string; grau: Grau; evidencias: { instrumento: string; texto: string; referencia: Referencia }[] }>;
		combinacoes: { condicoes: Condicao[]; compativel: boolean; texto: string; referencias: Referencia[] }[];
		alertas: { tipo: string; texto: string; referencias: Referencia[] }[];
	};
	referencias: Referencia[];
}
