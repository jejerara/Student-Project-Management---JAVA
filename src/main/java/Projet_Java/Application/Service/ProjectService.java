package Projet_Java.Application.Service;

import Projet_Java.Application.Model.Pair;
import Projet_Java.Application.Model.Project;
import Projet_Java.Application.Repository.PairRepository;
import Projet_Java.Application.Repository.ProjectRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ProjectService {
    private final ProjectRepository projectRepository;
    private final PairRepository pairRepository;

    public ProjectService(ProjectRepository projectRepository,PairRepository pairRepository) {
        this.projectRepository = projectRepository;
        this.pairRepository=pairRepository;
    }

    public void createProject(Project project){
        projectRepository.save(project);
    }

    public List<Project> getProjects(){
        return projectRepository.findAll();
    }

    public List<Project> getProjectBySubject(String subject){
        return projectRepository.findBySubject(subject);
    }

    public Project getProjectByTopic(String topic){
        return projectRepository.findByTopic(topic);
    }

    @Transactional
    public void deleteProject(Project project){
        Project managedProject = projectRepository.findById(project.getId()).orElse(null);

        if (managedProject!=null && managedProject.getPairs() != null) { //On supprime tous les binomes du projet pour pouvoir supprimer le projet
            for (Pair pair : new ArrayList<>(managedProject.getPairs())) {
                pair.setProject(null);
                pairRepository.delete(pair);
            }
            projectRepository.flush(); // Forcer la synchronisation de la BDD
        }
        if (managedProject != null) {
            projectRepository.delete(managedProject);
        }
    }
}
