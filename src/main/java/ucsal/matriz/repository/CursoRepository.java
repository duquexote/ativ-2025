package ucsal.matriz.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ucsal.matriz.model.Curso;
import ucsal.matriz.model.Universidade;

import java.util.List;

@Repository
public interface CursoRepository extends JpaRepository<Curso, Long> {
    List<Curso> findByUniversidade(Universidade universidade);
}
