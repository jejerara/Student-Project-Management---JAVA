package Projet_Java.Application.Controller;

import Projet_Java.Application.Model.Pair;
import Projet_Java.Application.Model.Project;
import Projet_Java.Application.Model.Student;
import Projet_Java.Application.Service.PairService;
import Projet_Java.Application.Service.StudentService;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ChoiceBox;
import javafx.stage.Stage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import java.util.Comparator;

import java.util.List;

@Component
public class CreatePairController {
    Stage stage;
    @Autowired
    private PairService pairService;
    @Autowired
    private StudentService studentService;

    @Autowired
    private DisplayProjectController displayProjectController;
    private Project project;
    //Recupere les elements present sur l'interface graphique grace aux fichiers FXML qui sont liés a ce controller

    @FXML
    private ChoiceBox<Student> student1ChoiceBox;
    @FXML
    private ChoiceBox<Student> student2ChoiceBox;

    //Ces fonctions sont activé quand les boutons de l'interface graphique sont activés
    @FXML
    public void createPair(){
        Student selectedStudent1 = student1ChoiceBox.getSelectionModel().getSelectedItem();
        Student selectedStudent2 = student2ChoiceBox.getSelectionModel().getSelectedItem();
        List<Pair> pairs=pairService.getAllPairByProject(project);
        if(selectedStudent1==null || selectedStudent2==null){
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Erreur");
            alert.setHeaderText(null);
            alert.setContentText("Veuillez choisir 2 étudiants!");
            alert.showAndWait();
        }
        else if(selectedStudent1.equals(selectedStudent2)){
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Erreur");
            alert.setHeaderText(null);
            alert.setContentText("Veuillez choisir 2 étudiants differents!");
            alert.showAndWait();
        }
        else{
            //Verification que les etudiants ne sont pas dans d'autres binomes avant de le creer
            boolean isContained1=false;
            boolean isContained2=false;
            for(Pair p:pairs){
                Student[] students = p.getStudents().toArray(new Student[0]);
                if(students[0].equals(selectedStudent1) || students[1].equals(selectedStudent1)){
                    isContained1=true;
                    break;
                }
                if(students[0].equals(selectedStudent2) || students[1].equals(selectedStudent2)){
                    isContained2=true;
                    break;
                }
            }
            if(isContained1){
                Alert alert = new Alert(Alert.AlertType.WARNING);
                alert.setTitle("Erreur");
                alert.setHeaderText(null);
                alert.setContentText("L'etudiant "+selectedStudent1+" appartient deja a un binome pour ce projet");
                alert.showAndWait();
            }
            else if(isContained2){
                Alert alert = new Alert(Alert.AlertType.WARNING);
                alert.setTitle("Erreur");
                alert.setHeaderText(null);
                alert.setContentText("L'etudiant "+selectedStudent2+" appartient deja a un binome pour ce projet");
                alert.showAndWait();
            }
            else{
                Pair pair=new Pair(project,selectedStudent1,selectedStudent2);
                pairService.createPair(pair);
                //On reinitialise les champs
                student1ChoiceBox.setValue(null);
                student2ChoiceBox.setValue(null);
                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setTitle("Information");
                alert.setHeaderText(null);
                alert.setContentText("Binome crée avec succès!");
                alert.showAndWait();
                displayProjectController.addPairToTable(pair);
                //On ferme la fenetre
                stage.close();
            }
        }
    }

    public void initialize(Project currentProject,Stage stage) {
        List<Student> students=studentService.getAllStudent();
        //Tri des etudians par ordre alphabetique du nom de famille
        students.sort(Comparator.comparing(Student::getLastName));
        //Remplit les choiceBox de tous les étudiants present dans la base de données
        student1ChoiceBox.getItems().setAll(students);
        student2ChoiceBox.getItems().setAll(students);
        this.project=currentProject;
        this.stage=stage;
    }
}
