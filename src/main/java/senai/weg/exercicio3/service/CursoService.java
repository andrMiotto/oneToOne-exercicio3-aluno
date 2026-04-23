package senai.weg.exercicio3.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
import senai.weg.exercicio3.dto.curso.CursoRequest;
import senai.weg.exercicio3.dto.curso.CursoResponse;
import senai.weg.exercicio3.mapper.CursoMapper;
import senai.weg.exercicio3.model.Aluno;
import senai.weg.exercicio3.model.Curso;
import senai.weg.exercicio3.repository.AlunoRepository;
import senai.weg.exercicio3.repository.CursoRepository;

@Service
@RequiredArgsConstructor

public class CursoService {
    private final CursoRepository cursoRepository;
    private final CursoMapper cursoMapper;
    private final AlunoRepository alunoRepository;

    public CursoResponse create(CursoRequest cursoRequest) {

        Curso curso = cursoMapper.toEntity(cursoRequest);

        Curso cursoSalvo = cursoRepository.save(curso);

        CursoResponse cursoResponse = cursoMapper.toResponse(cursoSalvo);

        return cursoResponse;

    }

    public List<CursoResponse> listAll() {
        List<Curso> cursos = cursoRepository.findAll();

        if (cursos.isEmpty()) {
            throw new RuntimeException("nao existe nenhum Curso cadastrado");
        } else {
            List<CursoResponse> dtos = new ArrayList<>();

            for (Curso curso : cursos) {
                dtos.add(cursoMapper.toResponse(curso));
            }
            return dtos;
        }

    }

    public CursoResponse findById(long id) {

        Curso curso = cursoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Nao existe nenhum Curso com esse id"));

        return cursoMapper.toResponse(curso);
    }

    public CursoResponse update(long id, CursoRequest cursoRequest) {

        Curso curso = cursoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Nao existe nenhum Curso com esse id"));

        curso.setNome(cursoRequest.nome());

        Curso cursoSalvo = cursoRepository.save(curso);

        return cursoMapper.toResponse(cursoSalvo);

    }

    public void delete(long id) {

        Curso curso = cursoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Nao existe nenhum Curso com esse id"));

        cursoRepository.delete(curso);

    }

    public CursoResponse adicionarAluno(long cursoId, long alunoId) {

        Curso curso = cursoRepository.findById(cursoId)
                .orElseThrow(() -> new RuntimeException("Curso não encontrado"));

        Aluno aluno = alunoRepository.findById(alunoId)
                .orElseThrow(() -> new RuntimeException("Aluno não encontrado"));

        curso.getAlunos().add(aluno);
        aluno.getCursos().add(curso);

        Curso cursoSalvo = cursoRepository.save(curso);

        return cursoMapper.toResponse(cursoSalvo);
    }
}
