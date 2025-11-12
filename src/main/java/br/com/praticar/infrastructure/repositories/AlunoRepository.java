package br.com.praticar.infrastructure.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import br.com.praticar.domain.entities.Aluno;

@Repository
public interface AlunoRepository extends JpaRepository<Aluno, Long>{

	@EntityGraph(attributePaths = "turmas")
	Optional<Aluno> findByIdAluno(Long id);
}
