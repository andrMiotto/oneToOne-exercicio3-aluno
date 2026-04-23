package senai.weg.exercicio3.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;
import senai.weg.exercicio3.dto.aluno.AlunoRequest;
import senai.weg.exercicio3.dto.aluno.AlunoResponse;
import senai.weg.exercicio3.service.AlunoService;

@RequestMapping("aluno")
@RestController
@RequiredArgsConstructor
public class AlunoController {

    private final AlunoService alunoService;

    @PostMapping("/register")
    public ResponseEntity<AlunoResponse> create(@RequestBody AlunoRequest alunoRequest) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(alunoService.create(alunoRequest));
    }

    @GetMapping("/list")
    public ResponseEntity<List<AlunoResponse>> listAll() {
        return ResponseEntity.status(HttpStatus.OK)
                .body(alunoService.listAll());
    }

    @GetMapping("/list/{id}")
    public ResponseEntity<AlunoResponse> findById(@PathVariable long id) {
        return ResponseEntity.status(HttpStatus.OK)
                .body(alunoService.findById(id));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<AlunoResponse> update(@PathVariable long id,
            @RequestBody AlunoRequest alunoRequest) {

        return ResponseEntity.status(HttpStatus.OK)
                .body(alunoService.update(id, alunoRequest));

    }

    @DeleteMapping("delete/{id}")
    public ResponseEntity<Void> delete(@PathVariable long id) {
        alunoService.delete(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();

    }

    @PostMapping("/{alunoId}/curso/{cursoId}")
    public ResponseEntity<AlunoResponse> adicionarCurso(@PathVariable long alunoId,
            @PathVariable long cursoId) {
        return ResponseEntity.status(HttpStatus.OK)
                .body(alunoService.adicionarCurso(alunoId, cursoId));
    }

}
