package br.com.praticar.domain.handlers;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import br.com.praticar.domain.exceptions.AlunoJaCadastradoNaTurmaException;
import br.com.praticar.domain.exceptions.AlunoNaoEncontradoException;
import br.com.praticar.domain.exceptions.TurmaCheiaException;
import br.com.praticar.domain.exceptions.TurmaNaoEncontradaException;

@ControllerAdvice
public class GlobalExceptionHandler {

	private ResponseEntity<Object> criaResponse(HttpStatus status, Exception ex) {

		Map<String, Object> body = new HashMap<String, Object>();
		body.put("timestamp", LocalDateTime.now());
		body.put("status", status.value());
		body.put("message", ex.getMessage());

		return ResponseEntity.status(status.value()).body(body);
	}

	@ExceptionHandler(AlunoJaCadastradoNaTurmaException.class)
	public ResponseEntity<Object> handlerAlunoJaCadastradoNaTurma(AlunoJaCadastradoNaTurmaException ex) {
		return criaResponse(HttpStatus.CONFLICT, ex);
	}

	@ExceptionHandler(AlunoNaoEncontradoException.class)
	public ResponseEntity<Object> handlerAlunoNaoEncontrado(AlunoNaoEncontradoException ex) {
		return criaResponse(HttpStatus.NOT_FOUND, ex);
	}

	@ExceptionHandler(TurmaCheiaException.class)
	public ResponseEntity<Object> handlerTurmaCheia(TurmaCheiaException ex) {
		return criaResponse(HttpStatus.UNPROCESSABLE_ENTITY, ex);
	}

	@ExceptionHandler(TurmaNaoEncontradaException.class)
	public ResponseEntity<Object> handlerTurmaNaoEncontrada(TurmaNaoEncontradaException ex) {
		return criaResponse(HttpStatus.NOT_FOUND, ex);
	}

}
