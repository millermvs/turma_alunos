package br.com.praticar.domain.services;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.praticar.domain.dtos.request.aluno.AdicionarAlunoNaTurmaRequestDto;
import br.com.praticar.domain.dtos.request.aluno.CadastrarAlunoRequestDto;
import br.com.praticar.domain.dtos.response.aluno.AdicionarAlunoNaTurmaResponseDto;
import br.com.praticar.domain.dtos.response.aluno.CadastrarAlunoResponseDto;
import br.com.praticar.domain.dtos.response.aluno.ConsultarAlunoResponseDto;
import br.com.praticar.domain.dtos.response.turma.TurmaResponseDto;
import br.com.praticar.domain.entities.Aluno;
import br.com.praticar.domain.exceptions.AlunoJaCadastradoNaTurmaException;
import br.com.praticar.domain.exceptions.AlunoNaoEncontradoException;
import br.com.praticar.domain.exceptions.TurmaCheiaException;
import br.com.praticar.domain.exceptions.TurmaNaoEncontradaException;
import br.com.praticar.infrastructure.repositories.AlunoRepository;
import br.com.praticar.infrastructure.repositories.TurmaRepository;
import jakarta.transaction.Transactional;

@Service
public class AlunoService {

	@Autowired
	private AlunoRepository alunoRepository;

	@Autowired
	private TurmaRepository turmaRepository;

	@Transactional
	public CadastrarAlunoResponseDto cadastrarAlunoNovo(CadastrarAlunoRequestDto request) {

		var turmaFound = turmaRepository.findById(request.getIdTurma()).orElseThrow(TurmaNaoEncontradaException::new);

		if (turmaFound.getAlunos().size() > 4)
			throw new TurmaCheiaException();

		var alunoNovo = new Aluno();

		alunoNovo.setNome(request.getNome());
		alunoNovo.setCpf(request.getCpf());
		alunoNovo.setEmail(request.getEmail());
		alunoRepository.save(alunoNovo);

		turmaFound.getAlunos().add(alunoNovo);
		turmaRepository.save(turmaFound);

		var response = new CadastrarAlunoResponseDto();
		response.setIdAluno(alunoNovo.getIdAluno());
		response.setNome(alunoNovo.getNome());
		response.setCpf(alunoNovo.getCpf());
		response.setEmail(alunoNovo.getEmail());
		response.setNomeTurma(turmaFound.getNomeTurma());
		response.setResposta("Aluno " + alunoNovo.getNome() + " foi cadastrado.");

		return response;
	}

	@Transactional
	public AdicionarAlunoNaTurmaResponseDto cadastrarAlunoNaTurma(AdicionarAlunoNaTurmaRequestDto request) {

		var turmaFound = turmaRepository.findById(request.getIdTurma()).orElseThrow(TurmaNaoEncontradaException::new);

		var alunoFound = alunoRepository.findById(request.getIdAluno()).orElseThrow(AlunoNaoEncontradoException::new);

		if (turmaFound.getAlunos().size() > 4)
			throw new TurmaCheiaException();

		if (turmaFound.getAlunos().contains(alunoFound))
			throw new AlunoJaCadastradoNaTurmaException();

		turmaFound.getAlunos().add(alunoFound);
		turmaRepository.save(turmaFound);

		var response = new AdicionarAlunoNaTurmaResponseDto();
		response.setNomeAluno(alunoFound.getNome());
		response.setNomeTurma(turmaFound.getNomeTurma());
		response.setResposta(
				"O aluno " + alunoFound.getNome() + " foi adicionado na turma " + turmaFound.getNomeTurma() + ".");

		return response;

	}

	public ConsultarAlunoResponseDto consultarAluno(Long id) {
		var alunoFound = alunoRepository.findByIdAluno(id).orElseThrow(AlunoNaoEncontradoException::new);

		List<TurmaResponseDto> listaTurmas = new ArrayList<TurmaResponseDto>();

		for (var turmas : alunoFound.getTurmas()) {
			var turma = new TurmaResponseDto();
			turma.setIdTurma(turmas.getIdTurma());
			turma.setNomeTurma(turmas.getNomeTurma());
			turma.setAnoLetivo(turmas.getAnoLetivo());
			listaTurmas.add(turma);
		}

		var response = new ConsultarAlunoResponseDto();
		response.setIdAluno(alunoFound.getIdAluno());
		response.setNome(alunoFound.getNome());
		response.setTurmas(listaTurmas);

		return response;

	}

}
