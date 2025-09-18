package ucsal.matriz.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ucsal.matriz.model.Disciplina;
import ucsal.matriz.model.Grade;

import java.util.List;

@Repository
public interface DisciplinaRepository extends JpaRepository<Disciplina, Long> {
    List<Disciplina> findByGrade(Grade grade);
}
