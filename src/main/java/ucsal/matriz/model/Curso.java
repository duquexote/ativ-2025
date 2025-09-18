package ucsal.matriz.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Curso {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String nome;
    
    @ManyToOne
    @JoinColumn(name = "universidade_id")
    private Universidade universidade;
    
    @OneToMany(mappedBy = "curso", cascade = CascadeType.ALL)
    private List<Grade> grades = new ArrayList<>();
}
