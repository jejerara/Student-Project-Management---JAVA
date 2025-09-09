package Projet_Java.Application.Service;

import Projet_Java.Application.Model.Pair;
import Projet_Java.Application.Model.Project;
import Projet_Java.Application.Repository.PairRepository;
import Projet_Java.Application.Repository.ProjectRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PairService {
    private final PairRepository pairRepository;
    private final ProjectRepository projectRepository;

    @PersistenceContext
    private EntityManager entityManager;

    public PairService(PairRepository pairRepository, ProjectRepository projectRepository) {
        this.pairRepository = pairRepository;
        this.projectRepository = projectRepository;
    }

    public List<Pair> getAllPairByProject(Project project){
        return pairRepository.findByProject(project);
    }

    public void createPair(Pair pair){
        pairRepository.save(pair);
        projectRepository.save(pair.getProject());
    }
    
    @Transactional
    public void deletePair(Long id) {
        Pair pair = pairRepository.findById(id).orElse(null);
        Query query = entityManager.createQuery("DELETE FROM Pair p WHERE p.id = :id");//Requete directement en SQL, l'explication de ce choix se trouve dans les difficultés rencontrées du dev.pdf
        query.setParameter("id", id);
        int result = query.executeUpdate();

        if (pair != null) {
            Project project = pair.getProject();
            // Mise à jour du compte des paires dans le projet
            project.setCount_pair(project.getCount_pair() - 1);
            projectRepository.save(project);
            projectRepository.flush();

            // Mise à jour des numéros de groupe pour les paires restantes
            List<Pair> pairsToUpdate = pairRepository.findByProject(project);
            for (Pair p : pairsToUpdate) {
                if (p.getGroupNumber() > pair.getGroupNumber()) {
                    p.setGroupNumber(p.getGroupNumber() - 1);
                }
            }
            pairRepository.saveAll(pairsToUpdate);
        }
    }

}
