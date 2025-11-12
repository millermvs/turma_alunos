package br.com.praticar.domain.exceptions;

public class TurmaCheiaException extends RuntimeException{

	private static final long serialVersionUID = 1L;
	
	@Override
	public String getMessage() {
		return "Turma está cheia.";
	}

}
