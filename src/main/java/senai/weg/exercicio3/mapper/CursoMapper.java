package senai.weg.exercicio3.mapper;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

import senai.weg.exercicio3.dto.aluno.AlunoResumo;
import senai.weg.exercicio3.dto.curso.CursoRequest;
import senai.weg.exercicio3.dto.curso.CursoResponse;
import senai.weg.exercicio3.dto.curso.CursoResumo;
import senai.weg.exercicio3.model.Curso;

@Component
public class CursoMapper {

    @Autowired
    @Lazy
    private AlunoMapper alunoMapper;

    public Curso toEntity(CursoRequest cursoRequest) {
        return new Curso(cursoRequest.nome());
    }

    public CursoResponse toResponse(Curso curso) {
        List<AlunoResumo> alunos = curso.getAlunos().stream()
                .map(alunoMapper::toAlunoResumo)
                .toList();

        return new CursoResponse(curso.getId(), curso.getNome(), alunos);
    }

    public CursoResumo toCursoResumo(Curso curso) {
        return new CursoResumo(curso.getId(), curso.getNome());
    }
}
