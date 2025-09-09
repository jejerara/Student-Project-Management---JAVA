package Projet_Java.Application.Controller;

import Projet_Java.Application.Model.Pair;
import Projet_Java.Application.Model.Project;
import Projet_Java.Application.Model.Student;
import Projet_Java.Application.Service.PairService;
import Projet_Java.Application.Service.StudentService;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.*;

import static java.lang.Integer.parseInt;

@Component
public class ModifyPairController {
    Pair pair;
    Stage stage;
    @Autowired
    private PairService pairService;
    @Autowired
    private StudentService studentService;
    @Autowired
    private DisplayProjectController controller;

    //Recupere les elements present sur l'interface graphique grace aux fichiers FXML qui sont liés a ce controller
    @FXML
    private TextField student1TextField;
    @FXML
    private TextField student2TextField;
    @FXML
    private TextField grade1TextField;
    @FXML
    private TextField grade2TextField;
    @FXML
    private TextField commonGradeTextField;
    @FXML
    private DatePicker submissionDatePicker;

    public void configure(Pair currentPair,Stage stage) {
        //Remplir le nom des etudiants du binome
        pair=currentPair;
        List<Student> students=studentService.getAllStudent();
        students.sort(Comparator.comparing(Student::getLastName));
        Set<Student> studentSet=currentPair.getStudents();
        Iterator<Student> it = studentSet.iterator();

        if (it.hasNext()) {
            Student student1 = it.next();
            student1TextField.setText(student1.toString());
        }
        if (it.hasNext()) {
            Student student2 = it.next();
            student2TextField.setText(student2.toString());
        }
        if(pair.getGrade_student1()!=0){
            grade1TextField.setText(""+pair.getGrade_student1());
        }
        if(pair.getGrade_student2()!=0){
            grade2TextField.setText(""+pair.getGrade_student2());
        }
        if(pair.getShared_grade()!=0){
            commonGradeTextField.setText(""+pair.getShared_grade());
        }
        if(pair.getSubmissionDate()!=null){
            submissionDatePicker.setValue(pair.getSubmissionDate());
        }

        this.stage=stage;
    }
    //Ces fonctions sont activé quand les boutons de l'interface graphique sont activés
    @FXML
    private void modifyPair(){//Attribution des notes
        if(commonGradeTextField.getText().equals("") || grade1TextField.getText().equals("") ||grade2TextField.getText().equals("")){
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Erreur");
            alert.setHeaderText(null);
            alert.setContentText("Veuillez remplir toutes les notes");
            alert.showAndWait();
            return;
        }
        if(submissionDatePicker.getValue()==null){
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Erreur");
            alert.setHeaderText(null);
            alert.setContentText("Une date est necessaire au rendu du projet");
            alert.showAndWait();
            return;
        }
        if(parseInt(grade1TextField.getText())<0 || parseInt(grade1TextField.getText())>20){
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Erreur");
            alert.setHeaderText(null);
            alert.setContentText("La note de l'eleve 1 doit est comprise entre 0 et 20");
            alert.showAndWait();
            return;
        }
        if(parseInt(grade2TextField.getText())<0 || parseInt(grade2TextField.getText())>20){
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Erreur");
            alert.setHeaderText(null);
            alert.setContentText("La note de l'eleve 2 doit est comprise entre 0 et 20");
            alert.showAndWait();
            return;
        }
        if(parseInt(commonGradeTextField.getText())<0 || parseInt(commonGradeTextField.getText())>20){
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Erreur");
            alert.setHeaderText(null);
            alert.setContentText("La note commune doit est comprise entre 0 et 20");
            alert.showAndWait();
            return;
        }
        pair.setGrade_student1(parseInt(grade1TextField.getText()));
        pair.setGrade_student2(parseInt(grade2TextField.getText()));
        pair.setShared_grade(parseInt(commonGradeTextField.getText()));
        pair.setSubmissionDate(submissionDatePicker.getValue());
        pairService.createPair(pair);
        grade1TextField.setText(null);
        grade2TextField.setText(null);
        commonGradeTextField.setText(null);
        submissionDatePicker.setValue(null);
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Information");
        alert.setHeaderText(null);
        alert.setContentText("Notes mis à jour avec succès!");
        alert.showAndWait();
        //On ferme la fenetre
        stage.close();
        Project project=pair.getProject();
        controller.initializeProject(project);
    }
    @FXML
    private void deletePair(){//Suppression du binome
        pairService.deletePair(pair.getId());
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Information");
        alert.setHeaderText(null);
        alert.setContentText("Binome supprimé avec succès!");
        alert.showAndWait();
        //On ferme la fenetre
        stage.close();
        Project project=pair.getProject();
        controller.initializeProject(project);
    }

}
