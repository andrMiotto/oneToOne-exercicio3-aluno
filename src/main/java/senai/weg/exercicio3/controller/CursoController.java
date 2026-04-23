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
import senai.weg.exercicio3.dto.curso.CursoRequest;
import senai.weg.exercicio3.dto.curso.CursoResponse;
import senai.weg.exercicio3.service.CursoService;

@RequestMapping("curso")
@RestController
@RequiredArgsConstructor
public class CursoController {

    private final CursoService cursoService;

    @PostMapping("/register")
    public ResponseEntity<CursoResponse> create(@RequestBody CursoRequest cursoRequest) {
        return ResponseEntity.status(HttpStatus.OK)
                .body(cursoService.create(cursoRequest));
    }

    @GetMapping("/list")
    public ResponseEntity<List<CursoResponse>> listAll() {
        return ResponseEntity.status(HttpStatus.OK)
                .body(cursoService.listAll());
    }

    @GetMapping("/list/{id}")
    public ResponseEntity<CursoResponse> findById(long id) {
        return ResponseEntity.status(HttpStatus.OK)
                .body(cursoService.findById(id));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<CursoResponse> update(@PathVariable long id,
            @RequestBody CursoRequest cursoRequest) {

        return ResponseEntity.status(HttpStatus.OK)
                .body(cursoService.update(id, cursoRequest));

    }

    @DeleteMapping("delete/{id}")
    public ResponseEntity<Void> delete(long id) {
        cursoService.delete(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();

    }

}
