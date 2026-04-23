package senai.weg.exercicio3.dto.aluno;

import java.util.List;

import senai.weg.exercicio3.dto.curso.CursoResumo;

public record AlunoResponse(

     Long id,
     String nome,
     List<CursoResumo> cursos

) {
}
