package Projet_Java.Application.Repository;

import Projet_Java.Application.Model.Pair;
import Projet_Java.Application.Model.Project;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PairRepository extends JpaRepository<Pair,Long> {//Permet de se connecter a la table ayant des entités du type Pair et ayant un id de type Long dans la base de données
    List<Pair> findByProject(Project project);
}