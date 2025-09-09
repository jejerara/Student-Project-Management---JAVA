package Projet_Java.Application.Model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Data
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Table(name="Project")//Crée ou accède a la table Project pour y stocker les entités de la classe Project
public class Project {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)//Id généré automatiquement par la base de données
    private Long id;
    @Column(name="number_of_pairs")
    private Long count_pair=0L;
    @Column(name="topic")
    private String topic;
    @Column(name="subject")
    private String subject;
    @Column(name="final_Date")
    private LocalDate finalDate;
    @OneToMany(mappedBy = "project", fetch = FetchType.EAGER, cascade = CascadeType.ALL)//Necessaire a ce que la table de jointure entre les projets et les binomes fonctionne
    private List<Pair> pairs;

    public Project(String subject, String topic, LocalDate finalDate) {
        this.subject = subject;
        this.topic=topic;
        this.finalDate = finalDate;
        this.pairs=new ArrayList<>();
    }
}
