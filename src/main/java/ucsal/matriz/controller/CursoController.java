package ucsal.matriz.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ucsal.matriz.dto.CursoDTO;
import ucsal.matriz.service.CursoService;

import java.util.List;

@RestController
@RequestMapping("/api/cursos")
public class CursoController {

    @Autowired
    private CursoService cursoService;

    @GetMapping
    public ResponseEntity<List<CursoDTO>> findAll() {
        List<CursoDTO> cursos = cursoService.findAll();
        return ResponseEntity.ok(cursos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<CursoDTO> findById(@PathVariable Long id) {
        CursoDTO curso = cursoService.findById(id);
        if (curso != null) {
            return ResponseEntity.ok(curso);
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/universidade/{universidadeId}")
    public ResponseEntity<List<CursoDTO>> findByUniversidadeId(@PathVariable Long universidadeId) {
        List<CursoDTO> cursos = cursoService.findByUniversidadeId(universidadeId);
        return ResponseEntity.ok(cursos);
    }

    @PostMapping
    public ResponseEntity<CursoDTO> create(@RequestBody CursoDTO cursoDTO) {
        CursoDTO savedCurso = cursoService.save(cursoDTO);
        if (savedCurso != null) {
            return ResponseEntity.status(HttpStatus.CREATED).body(savedCurso);
        }
        return ResponseEntity.badRequest().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<CursoDTO> update(@PathVariable Long id, @RequestBody CursoDTO cursoDTO) {
        CursoDTO updatedCurso = cursoService.update(id, cursoDTO);
        if (updatedCurso != null) {
            return ResponseEntity.ok(updatedCurso);
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        cursoService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
