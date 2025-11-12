package br.com.praticar.domain.dtos.request.turma;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CadastrarTurmaRequestDto {
	
	private String nomeTurma;
	private String anoLetivo;

}
