package Projet_Java.Application.Repository;

import Projet_Java.Application.Model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepository extends JpaRepository<Student,Long> {//Permet de se connecter a la table ayant des entités du type Student et ayant un id de type Long dans la base de données
    //Optional<Student> findByFirstNameAndLastName(String firstName, String lastName);

    //List<Student> findByFormation(Formation formation);
    //Ces 2 fonctions nous ont permit de pouvoir tester nos données, mais ne sont plus utiles au fonctionnement du projet
}
