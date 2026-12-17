package br.com.neuroavalia.avaliacao.core.application.usecase.input;

import java.time.LocalDate;

public record CriarAvaliacao(String identificadorPaciente, LocalDate dataNascimento, String observacoes) {
}
