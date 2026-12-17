package br.com.neuroavalia.avaliacao.adapter.out.persistence.entity;

import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "avaliacao")
public class AvaliacaoEntity {

	@Id
	public UUID id;

	@Column(name = "identificador_paciente", nullable = false)
	public String identificadorPaciente;

	@Column(name = "data_nascimento")
	public LocalDate dataNascimento;

	public String observacoes;

	@Column(name = "criada_em", nullable = false)
	public OffsetDateTime criadaEm;

	@Column(name = "atualizada_em", nullable = false)
	public OffsetDateTime atualizadaEm;

	@JdbcTypeCode(SqlTypes.JSON)
	@Column(columnDefinition = "jsonb", nullable = false)
	public Map<String, AplicacaoJson> aplicacoes = new HashMap<>();
}
