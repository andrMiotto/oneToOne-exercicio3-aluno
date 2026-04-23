package senai.weg.exercicio3.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
import senai.weg.exercicio3.dto.aluno.AlunoRequest;
import senai.weg.exercicio3.dto.aluno.AlunoResponse;
import senai.weg.exercicio3.mapper.AlunoMapper;
import senai.weg.exercicio3.model.Aluno;
import senai.weg.exercicio3.model.Curso;
import senai.weg.exercicio3.repository.AlunoRepository;
import senai.weg.exercicio3.repository.CursoRepository;

@Service
@RequiredArgsConstructor
public class AlunoService {

    private final AlunoRepository alunoRepository;
    private final AlunoMapper alunoMapper;
    private final CursoRepository cursoRepository;

    public AlunoResponse create(AlunoRequest alunoRequest) {

        Aluno aluno = alunoMapper.toEntity(alunoRequest);

        Aluno alunoSalvo = alunoRepository.save(aluno);

        AlunoResponse alunoResponse = alunoMapper.toResponse(alunoSalvo);

        return alunoResponse;

    }

    public List<AlunoResponse> listAll() {
        List<Aluno> alunos = alunoRepository.findAll();

        if (alunos.isEmpty()) {
            throw new RuntimeException("nao existe nenhum Aluno cadastrado");
        } else {
            List<AlunoResponse> dtos = new ArrayList<>();

            for (Aluno aluno : alunos) {
                dtos.add(alunoMapper.toResponse(aluno));
            }
            return dtos;
        }

    }

    public AlunoResponse findById(long id) {

        Aluno aluno = alunoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Nao existe nenhum Aluno com esse id"));

        return alunoMapper.toResponse(aluno);
    }

    public AlunoResponse update(long id, AlunoRequest alunoRequest) {

        Aluno aluno = alunoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Nao existe nenhum Aluno com esse id"));

        aluno.setNome(alunoRequest.nome());

        Aluno alunoSalvo = alunoRepository.save(aluno);

        return alunoMapper.toResponse(alunoSalvo);

    }

    public void delete(long id) {

        Aluno aluno = alunoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Nao existe nenhum Aluno com esse id"));

        alunoRepository.delete(aluno);

    }

    public AlunoResponse adicionarCurso(long alunoId, long cursoId) {

        Curso curso = cursoRepository.findById(cursoId)
                .orElseThrow(() -> new RuntimeException("Curso não encontrado"));

        Aluno aluno = alunoRepository.findById(alunoId)
                .orElseThrow(() -> new RuntimeException("Aluno não encontrado"));

        curso.getAlunos().add(aluno);
        aluno.getCursos().add(curso);

        Aluno alunoSalvo = alunoRepository.save(aluno);

        return alunoMapper.toResponse(alunoSalvo);
    }
}
