package Projet_Java.Application.Controller;

import Projet_Java.Application.JavaFXApplication;
import Projet_Java.Application.Model.Pair;
import Projet_Java.Application.Model.Project;
import Projet_Java.Application.Service.PairService;
import Projet_Java.Application.Model.Student;
import Projet_Java.Application.Service.ProjectService;
import javafx.beans.property.ReadOnlyStringWrapper;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.Period;
import java.util.List;
import java.util.Optional;
import java.util.Set;

import static java.lang.Double.max;

@Component
public class DisplayProjectController {
    private JavaFXApplication main;
    private Project project;
    //Recupere les elements present sur l'interface graphique grace aux fichiers FXML qui sont liés a ce controller

    @FXML
    private TextField idTextField;
    @FXML
    private TextField topicTextField;
    @FXML
    private TextField subjectTextField;
    @FXML
    private DatePicker finalDatePicker;
    @FXML
    private TableView<Pair> groupTable;
    @FXML
    private TableColumn<Pair, Long> numberColumn;
    @FXML
    private TableColumn<Pair, String> student1Column;
    @FXML
    private TableColumn<Pair, String> student2Column;
    @FXML
    private TableColumn<Pair, LocalDate> dateColumn;
    @FXML
    private TableColumn<Pair, Void> buttonColumn;

    @Autowired
    private PairService pairService;
    @Autowired
    private ProjectService projectService;

    public void setMain(JavaFXApplication main) {
        this.main = main;
    }

    public void initializeProject(Project project){
        //Remplit les champs avec les informations du projet
        idTextField.setText(project.getId().toString());
        topicTextField.setText(project.getTopic());
        subjectTextField.setText(project.getSubject());
        finalDatePicker.setValue(project.getFinalDate());
        List<Pair> pairs= pairService.getAllPairByProject(project);
        this.project=project;
        configureTablePair(pairs);
    }

    //Configure la table qui permet d'afficher la liste des binomes du projet
    public void configureTablePair(List<Pair> pairs) {
        numberColumn.setCellValueFactory(new PropertyValueFactory<>("groupNumber"));
        student1Column.setCellValueFactory(data -> new ReadOnlyStringWrapper(getStudentFromPair(data.getValue(), 0)));
        student2Column.setCellValueFactory(data -> new ReadOnlyStringWrapper(getStudentFromPair(data.getValue(), 1)));
        dateColumn.setCellValueFactory(new PropertyValueFactory<>("submissionDate"));
        groupTable.setItems(FXCollections.observableArrayList(pairs));
        styleTableColumn(numberColumn);
        styleTableColumn(student1Column);
        styleTableColumn(student2Column);
        styleTableColumn(dateColumn);
        buttonColumn.setCellFactory(param->new TableCell<Pair,Void>(){//Configure la colonne des boutons
            private final Button pairInterface=new Button("Pair Interface");

            {
                pairInterface.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white;");
            }
            @Override
            protected void updateItem(Void item,boolean empty){
                super.updateItem(item,empty);
                //Ne pas afficher le bouton si pas de project existant sur la ligne
                if(empty){
                    setGraphic(null);
                }
                else{
                    Pair currentPair=getTableView().getItems().get(getIndex());
                    pairInterface.setOnAction(event->main.openPairWindow(currentPair));//Lorsque le bouton est cliqué, la page d'interface du binome sera ouverte
                    setGraphic(pairInterface);//Affichage du bouton
                }
            }
        });
    }

    private <T> void styleTableColumn(TableColumn<Pair, T> column) {
        column.setCellFactory(tc -> new TableCell<Pair, T>() {
            @Override
            protected void updateItem(T item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || item == null) {
                    setText(null);
                    setGraphic(null);
                } else {
                    setText(item.toString());
                    setStyle("-fx-alignment: CENTER; -fx-padding: 5px;"); // Styliser la cellule
                }
            }
        });
    }


    private String getStudentFromPair(Pair pair, int index) { //Fonction qui va renvoyer un string avec le nom d'un etudiant avec sa note pour l'affichage
        Set<Student> students=pair.getStudents();
        Student[] studentArray = students.toArray(new Student[0]);
        return pair.getSubmissionDate()!=null ? studentArray[index].toString()+getGrade(index,pair) : studentArray[index].toString()+"(not defined yet)";
    }

    private String getGrade(int index,Pair pair) {//Calcul de la note finale
        double grade=0.0;
        if(index==0){
            grade=(pair.getShared_grade()+pair.getGrade_student1())/2.0;
        }else{
            grade=(pair.getShared_grade()+pair.getGrade_student2())/2.0;
        }
        if(finalDatePicker.getValue().isBefore(pair.getSubmissionDate())){//S'il y a des jours de retards, alors on retire autant de points que de jour passés
            Period period = Period.between(finalDatePicker.getValue(), pair.getSubmissionDate());
            int days = period.getDays();
            grade-=days;
        }
        return "("+max(grade,0.0)+")";//On renvoie la note ou 0 si elle est negative
    }
    //Ces fonctions sont activé quand les boutons de l'interface graphique sont activés
    @FXML
    private void getCreatePair() {
        Project currentProject=projectService.getProjectByTopic(topicTextField.getText());
        main.showPairForm(currentProject);
    }

    @FXML
    private void deleteProject(){
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Confirmation");
        alert.setHeaderText(null);
        alert.setContentText("Voulez-vous supprimer ce projet ?");
        Optional<ButtonType> result = alert.showAndWait();
        if (result.isPresent() && result.get() == ButtonType.CANCEL) {
            Alert alert2 = new Alert(Alert.AlertType.INFORMATION);
            alert2.setTitle("Information");
            alert2.setHeaderText(null);
            alert2.setContentText("Le projet n'a pas été supprimé");
            alert2.showAndWait();
        } else {
            // L'utilisateur a cliqué sur "OK" ou a fermé la boîte de dialogue
            projectService.deleteProject(project);
            Alert alert2 = new Alert(Alert.AlertType.INFORMATION);
            alert2.setTitle("Information");
            alert2.setHeaderText(null);
            alert2.setContentText("Le projet a bien été supprimé");
            alert2.showAndWait();
            try{
                main.showMainView();
            }catch(Exception e){
                e.printStackTrace();
            }
        }
    }

    @FXML
    private void goToProjects(){
        try{
            main.showMainView();
        }catch(Exception e){
            e.printStackTrace();
        }
    }


    public void addPairToTable(Pair pair) {
        groupTable.getItems().add(pair);
    }
}
