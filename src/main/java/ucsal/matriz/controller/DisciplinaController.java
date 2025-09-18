package ucsal.matriz.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ucsal.matriz.dto.DisciplinaDTO;
import ucsal.matriz.service.DisciplinaService;

import java.util.List;

@RestController
@RequestMapping("/api/disciplinas")
public class DisciplinaController {

    @Autowired
    private DisciplinaService disciplinaService;

    @GetMapping
    public ResponseEntity<List<DisciplinaDTO>> findAll() {
        List<DisciplinaDTO> disciplinas = disciplinaService.findAll();
        return ResponseEntity.ok(disciplinas);
    }

    @GetMapping("/{id}")
    public ResponseEntity<DisciplinaDTO> findById(@PathVariable Long id) {
        DisciplinaDTO disciplina = disciplinaService.findById(id);
        if (disciplina != null) {
            return ResponseEntity.ok(disciplina);
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/grade/{gradeId}")
    public ResponseEntity<List<DisciplinaDTO>> findByGradeId(@PathVariable Long gradeId) {
        List<DisciplinaDTO> disciplinas = disciplinaService.findByGradeId(gradeId);
        return ResponseEntity.ok(disciplinas);
    }

    @PostMapping
    public ResponseEntity<DisciplinaDTO> create(@RequestBody DisciplinaDTO disciplinaDTO) {
        DisciplinaDTO savedDisciplina = disciplinaService.save(disciplinaDTO);
        if (savedDisciplina != null) {
            return ResponseEntity.status(HttpStatus.CREATED).body(savedDisciplina);
        }
        return ResponseEntity.badRequest().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<DisciplinaDTO> update(@PathVariable Long id, @RequestBody DisciplinaDTO disciplinaDTO) {
        DisciplinaDTO updatedDisciplina = disciplinaService.update(id, disciplinaDTO);
        if (updatedDisciplina != null) {
            return ResponseEntity.ok(updatedDisciplina);
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        disciplinaService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
