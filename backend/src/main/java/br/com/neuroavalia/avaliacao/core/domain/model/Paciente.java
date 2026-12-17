package br.com.neuroavalia.avaliacao.core.domain.model;

import java.time.LocalDate;

/**
 * Dados mínimos do paciente. O identificador deve ser um código interno do consultório, não o nome,
 * para reduzir a exposição de dado pessoal sensível.
 */
public record Paciente(String identificador, LocalDate dataNascimento) {
}
