package ucsal.matriz.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ucsal.matriz.dto.UniversidadeDTO;
import ucsal.matriz.model.Universidade;
import ucsal.matriz.repository.UniversidadeRepository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class UniversidadeService {

    @Autowired
    private UniversidadeRepository universidadeRepository;

    public List<UniversidadeDTO> findAll() {
        return universidadeRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public UniversidadeDTO findById(Long id) {
        Optional<Universidade> universidade = universidadeRepository.findById(id);
        return universidade.map(this::convertToDTO).orElse(null);
    }

    public UniversidadeDTO save(UniversidadeDTO universidadeDTO) {
        Universidade universidade = convertToEntity(universidadeDTO);
        universidade = universidadeRepository.save(universidade);
        return convertToDTO(universidade);
    }

    public UniversidadeDTO update(Long id, UniversidadeDTO universidadeDTO) {
        if (universidadeRepository.existsById(id)) {
            Universidade universidade = convertToEntity(universidadeDTO);
            universidade.setId(id);
            universidade = universidadeRepository.save(universidade);
            return convertToDTO(universidade);
        }
        return null;
    }

    public void delete(Long id) {
        universidadeRepository.deleteById(id);
    }

    private UniversidadeDTO convertToDTO(Universidade universidade) {
        return new UniversidadeDTO(universidade.getId(), universidade.getNome());
    }

    private Universidade convertToEntity(UniversidadeDTO universidadeDTO) {
        Universidade universidade = new Universidade();
        universidade.setId(universidadeDTO.getId());
        universidade.setNome(universidadeDTO.getNome());
        return universidade;
    }
}
