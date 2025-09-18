package ucsal.matriz.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ucsal.matriz.model.Universidade;

@Repository
public interface UniversidadeRepository extends JpaRepository<Universidade, Long> {
}
