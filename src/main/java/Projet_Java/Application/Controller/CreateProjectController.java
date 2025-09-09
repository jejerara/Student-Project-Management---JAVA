package Projet_Java.Application.Controller;

import Projet_Java.Application.Model.Project;
import Projet_Java.Application.Service.ProjectService;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
public class CreateProjectController {
    Stage stage;
    @Autowired
    private ProjectService projectService;
    @Autowired
    private InterfaceController interfaceController;
    //Recupere les elements present sur l'interface graphique grace aux fichiers FXML qui sont liés a ce controller

    @FXML
    private TextField subjectTextField;
    @FXML
    private TextField topicTextField;
    @FXML
    private DatePicker deadlineDatePicker;

    //Ces fonctions sont activé quand les boutons de l'interface graphique sont activés
    @FXML
    private void createProject(){
        String subject=subjectTextField.getText();
        String topic=topicTextField.getText();
        LocalDate deadline=deadlineDatePicker.getValue();
        if(subject.equals("") || topic.equals("") ){
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Erreur");
            alert.setHeaderText(null);
            alert.setContentText("Veuillez remplir la matiere et le sujet");
            alert.showAndWait();
            return;
        }
        if(deadlineDatePicker.getValue()==null){
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Erreur");
            alert.setHeaderText(null);
            alert.setContentText("Une date de rendu est necessaire a la creation d'un projet");
            alert.showAndWait();
        }
        else if(deadline.isBefore(LocalDate.now())){
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Erreur");
            alert.setHeaderText(null);
            alert.setContentText("La date de rendue choisie est deja passée");
            alert.showAndWait();
        }
        else{
            Project project=new Project(subject,topic,deadline);
            projectService.createProject(project);
            //On reinitialise les champs
            subjectTextField.setText(null);
            topicTextField.setText(null);
            deadlineDatePicker.setValue(null);
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Confirmation");
            alert.setHeaderText(null);
            alert.setContentText("Projet créé avec succès!");
            alert.showAndWait();
            interfaceController.addProjectToTable(project);
            //On ferme la fenetre
            stage.close();
        }
    }

    public void initialize(Stage secondaryStage) {
        this.stage=secondaryStage;
    }
}
