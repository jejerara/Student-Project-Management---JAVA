package Projet_Java.Application.Service;

import Projet_Java.Application.Model.Formation;
import Projet_Java.Application.Repository.FormationRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FormationService {//Cette classe a été utilisée pour créer des formations pour y inscrire les étudiants pour remplir la base de données
    private final FormationRepository formationRepository;

    public FormationService(FormationRepository formationRepository) {
        this.formationRepository = formationRepository;
    }

    public List<Formation> getFormations(){
        return formationRepository.findAll();
    }

    public void createFormation(Formation formation){
        formationRepository.save(formation);
    }
}
