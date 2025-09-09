package Projet_Java.Application.Model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name="Formation") //Crée ou accède a la table Formation pour y stocker les entités de la classe Formation
public class Formation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) //Id généré automatiquement par la base de données
    private Long id;
    @Column(name="Formation_Name")
    private FormationName formationName;
    @Column(name="Promotion")
    private Promotion promotion;
    @OneToMany(mappedBy="formation", fetch = FetchType.EAGER) //Necessaire a ce que la jointure entre etudiant et formation fonctionne
    private List<Student> students;

    public Formation(FormationName formationName, Promotion promotion) {
        this.formationName = formationName;
        this.promotion = promotion;
        this.students=new ArrayList<>();
    }
}
