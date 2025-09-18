package ucsal.matriz.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ucsal.matriz.dto.GradeDTO;
import ucsal.matriz.model.Curso;
import ucsal.matriz.model.Grade;
import ucsal.matriz.repository.CursoRepository;
import ucsal.matriz.repository.GradeRepository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class GradeService {

    @Autowired
    private GradeRepository gradeRepository;

    @Autowired
    private CursoRepository cursoRepository;

    public List<GradeDTO> findAll() {
        return gradeRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public GradeDTO findById(Long id) {
        Optional<Grade> grade = gradeRepository.findById(id);
        return grade.map(this::convertToDTO).orElse(null);
    }

    public List<GradeDTO> findByCursoId(Long cursoId) {
        Optional<Curso> curso = cursoRepository.findById(cursoId);
        if (curso.isPresent()) {
            return gradeRepository.findByCurso(curso.get()).stream()
                    .map(this::convertToDTO)
                    .collect(Collectors.toList());
        }
        return List.of();
    }

    public GradeDTO save(GradeDTO gradeDTO) {
        Optional<Curso> curso = cursoRepository.findById(gradeDTO.getCursoId());
        if (curso.isPresent()) {
            Grade grade = convertToEntity(gradeDTO, curso.get());
            grade = gradeRepository.save(grade);
            return convertToDTO(grade);
        }
        return null;
    }

    public GradeDTO update(Long id, GradeDTO gradeDTO) {
        if (gradeRepository.existsById(id)) {
            Optional<Curso> curso = cursoRepository.findById(gradeDTO.getCursoId());
            if (curso.isPresent()) {
                Grade grade = convertToEntity(gradeDTO, curso.get());
                grade.setId(id);
                grade = gradeRepository.save(grade);
                return convertToDTO(grade);
            }
        }
        return null;
    }

    public void delete(Long id) {
        gradeRepository.deleteById(id);
    }

    private GradeDTO convertToDTO(Grade grade) {
        return new GradeDTO(
                grade.getId(),
                grade.getCodigo(),
                grade.getCurso().getId()
        );
    }

    private Grade convertToEntity(GradeDTO gradeDTO, Curso curso) {
        Grade grade = new Grade();
        grade.setId(gradeDTO.getId());
        grade.setCodigo(gradeDTO.getCodigo());
        grade.setCurso(curso);
        return grade;
    }
}
