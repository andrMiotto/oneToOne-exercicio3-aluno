package senai.weg.exercicio3.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import senai.weg.exercicio3.model.Curso;

public interface CursoRepository extends JpaRepository<Curso, Long> {

}