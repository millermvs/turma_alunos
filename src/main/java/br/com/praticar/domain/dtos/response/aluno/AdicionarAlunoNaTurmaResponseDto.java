package br.com.praticar.domain.dtos.response.aluno;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AdicionarAlunoNaTurmaResponseDto {
	
	private String nomeAluno;
	private String nomeTurma;
	private String resposta;

}
