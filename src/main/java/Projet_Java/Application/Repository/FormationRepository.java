package Projet_Java.Application.Repository;

import Projet_Java.Application.Model.Formation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FormationRepository extends JpaRepository<Formation,Long> {//Permet de se connecter a la table ayant des entités du type Formation et ayant un id de type Long dans la base de données
}
