package br.com.praticar.domain.dtos.response.aluno;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CadastrarAlunoResponseDto {
	
	private Long idAluno;
	private String nome;
	private String cpf;
	private String email;
	private String nomeTurma;
	private String resposta;

}
