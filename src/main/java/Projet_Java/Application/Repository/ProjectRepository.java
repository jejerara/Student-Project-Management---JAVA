package Projet_Java.Application.Repository;

import Projet_Java.Application.Model.Project;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProjectRepository extends JpaRepository<Project,Long> {//Permet de se connecter a la table ayant des entités du type Formation et ayant un id de type Project dans la base de données
    List<Project> findBySubject(String subject);

    Project findByTopic(String topic);
}
