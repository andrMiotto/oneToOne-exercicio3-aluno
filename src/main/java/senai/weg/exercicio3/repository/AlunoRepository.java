package senai.weg.exercicio3.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import senai.weg.exercicio3.model.Aluno;

public interface AlunoRepository extends JpaRepository<Aluno, Long> {

}
