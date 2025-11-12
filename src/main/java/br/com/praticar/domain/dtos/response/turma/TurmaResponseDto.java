package br.com.praticar.domain.dtos.response.turma;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TurmaResponseDto {

	private Long idTurma;
	private String nomeTurma;
	private String anoLetivo;
}
