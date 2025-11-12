package br.com.praticar.domain.exceptions;

public class AlunoJaCadastradoNaTurmaException extends RuntimeException {

	private static final long serialVersionUID = 1L;
	
	@Override
	public String getMessage() {
		return "Aluno já cadastrado na turma.";
	}

}
