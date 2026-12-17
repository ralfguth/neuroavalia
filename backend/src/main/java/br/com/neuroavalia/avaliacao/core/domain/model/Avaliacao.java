package br.com.neuroavalia.avaliacao.core.domain.model;

import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

import br.com.neuroavalia.shared.core.domain.exception.ValorInvalidoException;

/** Avaliação de um paciente: o conjunto de instrumentos aplicados e suas respostas. */
public class Avaliacao {

	/** Os instrumentos do catálogo são para adultos. A ASRS foi validada a partir dos 18 anos. */
	public static final int IDADE_MINIMA = 18;

	private final UUID id;
	private final Paciente paciente;
	private final String observacoes;
	private final Instant criadaEm;
	private Instant atualizadaEm;
	private final Map<String, Aplicacao> aplicacoes;

	public Avaliacao(UUID id, Paciente paciente, String observacoes, Instant criadaEm, Instant atualizadaEm,
			Collection<Aplicacao> aplicacoes) {
		this.id = id;
		this.paciente = paciente;
		this.observacoes = observacoes;
		this.criadaEm = criadaEm;
		this.atualizadaEm = atualizadaEm;
		this.aplicacoes = new LinkedHashMap<>();
		aplicacoes.forEach(a -> this.aplicacoes.put(a.instrumentoId(), a));
	}

	public static Avaliacao nova(UUID id, Paciente paciente, String observacoes, Instant agora) {
		if (paciente.identificador() == null || paciente.identificador().isBlank()) {
			throw new ValorInvalidoException("Informe o identificador do paciente.");
		}
		if (paciente.dataNascimento() != null
				&& idadeEm(paciente.dataNascimento(), LocalDate.ofInstant(agora, ZoneOffset.UTC)) < IDADE_MINIMA) {
			throw new ValorInvalidoException(
					"Os instrumentos disponíveis são para adultos. O paciente precisa ter " + IDADE_MINIMA + " anos ou mais.");
		}
		Paciente normalizado = new Paciente(paciente.identificador().strip(), paciente.dataNascimento());
		return new Avaliacao(id, normalizado, observacoes, agora, agora, List.of());
	}

	/** Substitui as respostas do instrumento pelo conjunto informado. */
	public void registrarRespostas(String instrumentoId, Map<String, Integer> respostas, Instant agora) {
		aplicacoes.put(instrumentoId, new Aplicacao(instrumentoId, respostas, agora));
		atualizadaEm = agora;
	}

	public Optional<Aplicacao> aplicacao(String instrumentoId) {
		return Optional.ofNullable(aplicacoes.get(instrumentoId));
	}

	public Collection<Aplicacao> aplicacoes() {
		return aplicacoes.values();
	}

	public UUID id() {
		return id;
	}

	public Paciente paciente() {
		return paciente;
	}

	public String observacoes() {
		return observacoes;
	}

	public Instant criadaEm() {
		return criadaEm;
	}

	public Instant atualizadaEm() {
		return atualizadaEm;
	}

	static int idadeEm(LocalDate nascimento, LocalDate data) {
		return java.time.Period.between(nascimento, data).getYears();
	}
}
