package br.com.praticar.application;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.praticar.domain.dtos.request.aluno.AdicionarAlunoNaTurmaRequestDto;
import br.com.praticar.domain.dtos.request.aluno.CadastrarAlunoRequestDto;
import br.com.praticar.domain.dtos.response.aluno.AdicionarAlunoNaTurmaResponseDto;
import br.com.praticar.domain.dtos.response.aluno.CadastrarAlunoResponseDto;
import br.com.praticar.domain.dtos.response.aluno.ConsultarAlunoResponseDto;
import br.com.praticar.domain.services.AlunoService;

@RestController
@RequestMapping("/api/v1/alunos")
public class AlunoController {

	@Autowired
	private AlunoService alunoService;

	@PostMapping("cadastrar")
	public ResponseEntity<CadastrarAlunoResponseDto> post(@RequestBody CadastrarAlunoRequestDto request) {
		var response = alunoService.cadastrarAlunoNovo(request);
		return ResponseEntity.ok(response);
	}

	@PostMapping("add/turma")
	public ResponseEntity<AdicionarAlunoNaTurmaResponseDto> post(@RequestBody AdicionarAlunoNaTurmaRequestDto request) {
		var response = alunoService.cadastrarAlunoNaTurma(request);
		return ResponseEntity.ok(response);
	}

	@GetMapping("consultar/{id}")
	public ResponseEntity<ConsultarAlunoResponseDto> get(@PathVariable Long id) {
		var response = alunoService.consultarAluno(id);		
		return ResponseEntity.ok(response);
	}

}
