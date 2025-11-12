package br.com.praticar.domain.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.praticar.domain.dtos.request.turma.CadastrarTurmaRequestDto;
import br.com.praticar.domain.dtos.response.turma.CadastrarTurmaResponseDto;
import br.com.praticar.domain.entities.Turma;
import br.com.praticar.infrastructure.repositories.TurmaRepository;

@Service
public class TurmaService {
	
	@Autowired
	private TurmaRepository turmaRepository;

	public CadastrarTurmaResponseDto cadastrarTurma(CadastrarTurmaRequestDto request) {

		var novaTurma = new Turma();

		novaTurma.setNomeTurma(request.getNomeTurma());
		novaTurma.setAnoLetivo(request.getAnoLetivo());
		turmaRepository.save(novaTurma);

		var response = new CadastrarTurmaResponseDto();
		response.setIdTurma(novaTurma.getIdTurma());
		response.setNomeTurma(novaTurma.getNomeTurma());
		response.setAnoLetivo(novaTurma.getAnoLetivo());
		response.setResposta("Turma " + novaTurma.getNomeTurma() + " cadastrada.");

		return response;
	}

}
