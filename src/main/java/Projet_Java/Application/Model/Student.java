package Projet_Java.Application.Model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Data
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Table(name="Student")//Crée ou accède a la table Student pour y stocker les entités de la classe Student
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)//Id généré automatiquement par la base de données
    private Long id;
    @Column(name="First_Name")
    private String firstName;
    @Column(name="Last_Name")
    private String lastName;
    @ManyToOne
    @JoinColumn(name = "formation_id")//Jointure qui relie etudiant et formation
    private Formation formation;
    @ManyToMany(mappedBy = "students")//Necessaire a ce que la table de jointure entre les etudiants et les binomes fonctionne
    private List<Pair> projects_pair;


    public Student(String firstName, String lastName, Formation formation) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.formation = formation;
        this.projects_pair =new ArrayList<>();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Student student = (Student) o;
        return Objects.equals(id, student.id);
    }


    @Override
    public int hashCode() {
        return Objects.hash(id, firstName, lastName, formation);
    }

    @Override
    public String toString() {
        return
                 firstName+
                " " + lastName.toUpperCase();
    }
}
