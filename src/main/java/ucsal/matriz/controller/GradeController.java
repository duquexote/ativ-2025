package ucsal.matriz.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ucsal.matriz.dto.GradeDTO;
import ucsal.matriz.service.GradeService;

import java.util.List;

@RestController
@RequestMapping("/api/grades")
public class GradeController {

    @Autowired
    private GradeService gradeService;

    @GetMapping
    public ResponseEntity<List<GradeDTO>> findAll() {
        List<GradeDTO> grades = gradeService.findAll();
        return ResponseEntity.ok(grades);
    }

    @GetMapping("/{id}")
    public ResponseEntity<GradeDTO> findById(@PathVariable Long id) {
        GradeDTO grade = gradeService.findById(id);
        if (grade != null) {
            return ResponseEntity.ok(grade);
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/curso/{cursoId}")
    public ResponseEntity<List<GradeDTO>> findByCursoId(@PathVariable Long cursoId) {
        List<GradeDTO> grades = gradeService.findByCursoId(cursoId);
        return ResponseEntity.ok(grades);
    }

    @PostMapping
    public ResponseEntity<GradeDTO> create(@RequestBody GradeDTO gradeDTO) {
        GradeDTO savedGrade = gradeService.save(gradeDTO);
        if (savedGrade != null) {
            return ResponseEntity.status(HttpStatus.CREATED).body(savedGrade);
        }
        return ResponseEntity.badRequest().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<GradeDTO> update(@PathVariable Long id, @RequestBody GradeDTO gradeDTO) {
        GradeDTO updatedGrade = gradeService.update(id, gradeDTO);
        if (updatedGrade != null) {
            return ResponseEntity.ok(updatedGrade);
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        gradeService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
