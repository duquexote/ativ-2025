package ucsal.matriz.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ucsal.matriz.dto.UniversidadeDTO;
import ucsal.matriz.service.UniversidadeService;

import java.util.List;

@RestController
@RequestMapping("/api/universidades")
public class UniversidadeController {

    @Autowired
    private UniversidadeService universidadeService;

    @GetMapping
    public ResponseEntity<List<UniversidadeDTO>> findAll() {
        List<UniversidadeDTO> universidades = universidadeService.findAll();
        return ResponseEntity.ok(universidades);
    }

    @GetMapping("/{id}")
    public ResponseEntity<UniversidadeDTO> findById(@PathVariable Long id) {
        UniversidadeDTO universidade = universidadeService.findById(id);
        if (universidade != null) {
            return ResponseEntity.ok(universidade);
        }
        return ResponseEntity.notFound().build();
    }

    @PostMapping
    public ResponseEntity<UniversidadeDTO> create(@RequestBody UniversidadeDTO universidadeDTO) {
        UniversidadeDTO savedUniversidade = universidadeService.save(universidadeDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedUniversidade);
    }

    @PutMapping("/{id}")
    public ResponseEntity<UniversidadeDTO> update(@PathVariable Long id, @RequestBody UniversidadeDTO universidadeDTO) {
        UniversidadeDTO updatedUniversidade = universidadeService.update(id, universidadeDTO);
        if (updatedUniversidade != null) {
            return ResponseEntity.ok(updatedUniversidade);
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        universidadeService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
