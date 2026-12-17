package br.com.neuroavalia.avaliacao.adapter.in.rest.dto;

import java.time.LocalDate;

public record NovaAvaliacaoDTO(String identificadorPaciente, LocalDate dataNascimento, String observacoes) {
}
