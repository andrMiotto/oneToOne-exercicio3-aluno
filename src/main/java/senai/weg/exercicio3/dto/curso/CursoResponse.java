package senai.weg.exercicio3.dto.curso;

import java.util.List;

import senai.weg.exercicio3.dto.aluno.AlunoResumo;

public record CursoResponse(
        Long id,
        String nome,
        List<AlunoResumo> alunos) {

}
