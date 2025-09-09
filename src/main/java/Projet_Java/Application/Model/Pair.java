package Projet_Java.Application.Model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;


@Data
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Table(name="Pair")//Crée ou accède a la table Pair pour y stocker les entités de la classe Pair
public class Pair {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)//Id généré automatiquement par la base de données
    private Long id;
    @Column(name="group_number")
    private Long groupNumber;
    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
            name = "pair_student",
            joinColumns = @JoinColumn(name = "pair_id"),
            inverseJoinColumns = @JoinColumn(name = "student_id")
    )//Crée une table de jointure entre les etudiants et les binomes
    private Set<Student> students;
    @ManyToOne
    @JoinColumn(name="project_id")//Jointure qui relie au binome le projet correspondant
    private Project project;
    @Column(name="Shared_Grade")
    private int shared_grade;
    @Column(name="Student1_Grade")
    private int grade_student1;
    @Column(name="Student2_Grade")
    private int grade_student2;
    @Column(name="Submission_date")
    private LocalDate submissionDate;


    public Pair(Project project, Student student1, Student student2, LocalDate submissionDate) {
        this.project=project;
        this.students=new HashSet<>();
        students.add(student1);
        students.add(student2);
        this.shared_grade=0;
        this.grade_student1=0;
        this.grade_student2=0;
        this.submissionDate=submissionDate;
        project.setCount_pair(project.getCount_pair()+1);
        this.groupNumber=project.getCount_pair();
    }

    public Pair(Project project, Student student1, Student student2) {
        this.project=project;
        this.students=new HashSet<>();
        students.add(student1);
        students.add(student2);
        this.shared_grade=0;
        this.grade_student1=0;
        this.grade_student2=0;
        project.setCount_pair(project.getCount_pair()+1);
        this.groupNumber=project.getCount_pair();
    }

    public Pair(Project project, Student student1, Student student2, int shared_grade, int grade_student1, int grade_student2,LocalDate submissionDate) {
        this.project=project;
        this.students=new HashSet<>();
        students.add(student1);
        students.add(student2);
        this.shared_grade = shared_grade;
        this.grade_student1 = grade_student1;
        this.grade_student2 = grade_student2;
        this.submissionDate=submissionDate;
        project.setCount_pair(project.getCount_pair()+1);
        this.groupNumber=project.getCount_pair();
    }
}
