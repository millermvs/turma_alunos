package br.com.praticar.domain.dtos.response.aluno;

import java.util.ArrayList;
import java.util.List;

import br.com.praticar.domain.dtos.response.turma.TurmaResponseDto;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class ConsultarAlunoResponseDto {

	private Long idAluno;
	private String nome;
	private List<TurmaResponseDto> turmas = new ArrayList<TurmaResponseDto>();
}
