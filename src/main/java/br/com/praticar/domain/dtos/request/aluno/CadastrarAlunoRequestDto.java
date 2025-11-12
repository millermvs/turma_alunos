package br.com.praticar.domain.dtos.request.aluno;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CadastrarAlunoRequestDto {
	
	private Long idTurma;
	private String nome;
	private String cpf;
	private String email;
	private String nomeTurma;

}
