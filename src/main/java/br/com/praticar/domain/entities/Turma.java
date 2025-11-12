package br.com.praticar.domain.entities;

import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@NoArgsConstructor
@AllArgsConstructor
@ToString
@Getter
@Setter
@Entity
@Table(name = "turmas")
@EqualsAndHashCode (onlyExplicitlyIncluded = true)
public class Turma {

	@Id
	@Column
	@GeneratedValue(strategy = GenerationType.SEQUENCE)
	@EqualsAndHashCode.Include
	private Long idTurma;

	@Column(nullable = false, length = 4)
	private String nomeTurma;

	@Column(nullable = false, length = 4)
	private String anoLetivo;
	
	@ManyToMany(fetch = FetchType.LAZY)
	@JoinTable(name = "turmas_alunos", joinColumns = @JoinColumn (name = "id_turma", referencedColumnName = "idTurma"),
	inverseJoinColumns = @JoinColumn (name = "id_aluno", referencedColumnName = "idAluno"),
	uniqueConstraints = @UniqueConstraint(columnNames = {"id_turma","id_aluno"})
	)
	private Set<Aluno> alunos = new HashSet<Aluno>();
}
