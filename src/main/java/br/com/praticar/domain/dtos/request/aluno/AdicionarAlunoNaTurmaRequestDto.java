package br.com.praticar.domain.dtos.request.aluno;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AdicionarAlunoNaTurmaRequestDto {
	
	private Long idAluno;
	private Long idTurma;

}
