package ucsal.matriz.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ucsal.matriz.dto.CursoDTO;
import ucsal.matriz.model.Curso;
import ucsal.matriz.model.Universidade;
import ucsal.matriz.repository.CursoRepository;
import ucsal.matriz.repository.UniversidadeRepository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class CursoService {

    @Autowired
    private CursoRepository cursoRepository;

    @Autowired
    private UniversidadeRepository universidadeRepository;

    public List<CursoDTO> findAll() {
        return cursoRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public CursoDTO findById(Long id) {
        Optional<Curso> curso = cursoRepository.findById(id);
        return curso.map(this::convertToDTO).orElse(null);
    }

    public List<CursoDTO> findByUniversidadeId(Long universidadeId) {
        Optional<Universidade> universidade = universidadeRepository.findById(universidadeId);
        if (universidade.isPresent()) {
            return cursoRepository.findByUniversidade(universidade.get()).stream()
                    .map(this::convertToDTO)
                    .collect(Collectors.toList());
        }
        return List.of();
    }

    public CursoDTO save(CursoDTO cursoDTO) {
        Optional<Universidade> universidade = universidadeRepository.findById(cursoDTO.getUniversidadeId());
        if (universidade.isPresent()) {
            Curso curso = convertToEntity(cursoDTO, universidade.get());
            curso = cursoRepository.save(curso);
            return convertToDTO(curso);
        }
        return null;
    }

    public CursoDTO update(Long id, CursoDTO cursoDTO) {
        if (cursoRepository.existsById(id)) {
            Optional<Universidade> universidade = universidadeRepository.findById(cursoDTO.getUniversidadeId());
            if (universidade.isPresent()) {
                Curso curso = convertToEntity(cursoDTO, universidade.get());
                curso.setId(id);
                curso = cursoRepository.save(curso);
                return convertToDTO(curso);
            }
        }
        return null;
    }

    public void delete(Long id) {
        cursoRepository.deleteById(id);
    }

    private CursoDTO convertToDTO(Curso curso) {
        return new CursoDTO(
                curso.getId(),
                curso.getNome(),
                curso.getUniversidade().getId()
        );
    }

    private Curso convertToEntity(CursoDTO cursoDTO, Universidade universidade) {
        Curso curso = new Curso();
        curso.setId(cursoDTO.getId());
        curso.setNome(cursoDTO.getNome());
        curso.setUniversidade(universidade);
        return curso;
    }
}
