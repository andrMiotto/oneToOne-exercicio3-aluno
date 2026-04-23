package senai.weg.exercicio3.mapper;

import java.util.List;

import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

import lombok.RequiredArgsConstructor;
import senai.weg.exercicio3.dto.aluno.AlunoRequest;
import senai.weg.exercicio3.dto.aluno.AlunoResponse;
import senai.weg.exercicio3.dto.aluno.AlunoResumo;
import senai.weg.exercicio3.dto.curso.CursoResumo;
import senai.weg.exercicio3.model.Aluno;

@Component
@RequiredArgsConstructor
public class AlunoMapper {

    private final CursoMapper cursoMapper;

    public Aluno toEntity(AlunoRequest alunoRequest) {

        return new Aluno(alunoRequest.nome());

    }

    public AlunoResponse toResponse(Aluno aluno) {

        List<CursoResumo> cursos = aluno.getCursos().stream()
                .map(cursoMapper::toCursoResumo)
                .toList();

        return new AlunoResponse(aluno.getId(), aluno.getNome(), cursos);
    }

    public AlunoResumo toAlunoResumo(Aluno aluno) {
        return new AlunoResumo(aluno.getId(), aluno.getNome());
    }

}
