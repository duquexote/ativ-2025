package ucsal.matriz.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ucsal.matriz.dto.DisciplinaDTO;
import ucsal.matriz.model.Disciplina;
import ucsal.matriz.model.Grade;
import ucsal.matriz.repository.DisciplinaRepository;
import ucsal.matriz.repository.GradeRepository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class DisciplinaService {

    @Autowired
    private DisciplinaRepository disciplinaRepository;

    @Autowired
    private GradeRepository gradeRepository;

    public List<DisciplinaDTO> findAll() {
        return disciplinaRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public DisciplinaDTO findById(Long id) {
        Optional<Disciplina> disciplina = disciplinaRepository.findById(id);
        return disciplina.map(this::convertToDTO).orElse(null);
    }

    public List<DisciplinaDTO> findByGradeId(Long gradeId) {
        Optional<Grade> grade = gradeRepository.findById(gradeId);
        if (grade.isPresent()) {
            return disciplinaRepository.findByGrade(grade.get()).stream()
                    .map(this::convertToDTO)
                    .collect(Collectors.toList());
        }
        return List.of();
    }

    public DisciplinaDTO save(DisciplinaDTO disciplinaDTO) {
        Optional<Grade> grade = gradeRepository.findById(disciplinaDTO.getGradeId());
        if (grade.isPresent()) {
            Disciplina disciplina = convertToEntity(disciplinaDTO, grade.get());
            disciplina = disciplinaRepository.save(disciplina);
            return convertToDTO(disciplina);
        }
        return null;
    }

    public DisciplinaDTO update(Long id, DisciplinaDTO disciplinaDTO) {
        if (disciplinaRepository.existsById(id)) {
            Optional<Grade> grade = gradeRepository.findById(disciplinaDTO.getGradeId());
            if (grade.isPresent()) {
                Disciplina disciplina = convertToEntity(disciplinaDTO, grade.get());
                disciplina.setId(id);
                disciplina = disciplinaRepository.save(disciplina);
                return convertToDTO(disciplina);
            }
        }
        return null;
    }

    public void delete(Long id) {
        disciplinaRepository.deleteById(id);
    }

    private DisciplinaDTO convertToDTO(Disciplina disciplina) {
        return new DisciplinaDTO(
                disciplina.getId(),
                disciplina.getNome(),
                disciplina.getCargaHoraria(),
                disciplina.getGrade().getId()
        );
    }

    private Disciplina convertToEntity(DisciplinaDTO disciplinaDTO, Grade grade) {
        Disciplina disciplina = new Disciplina();
        disciplina.setId(disciplinaDTO.getId());
        disciplina.setNome(disciplinaDTO.getNome());
        disciplina.setCargaHoraria(disciplinaDTO.getCargaHoraria());
        disciplina.setGrade(grade);
        return disciplina;
    }
}
