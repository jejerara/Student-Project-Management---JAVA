package Projet_Java.Application.Controller;

import Projet_Java.Application.JavaFXApplication;
import Projet_Java.Application.Model.*;
import Projet_Java.Application.Service.ProjectService;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.List;

@Component
public class InterfaceController {

    private JavaFXApplication main;
    @Autowired
    private ProjectService projectService;

    public InterfaceController(){}
    //Recupere les elements present sur l'interface graphique grace aux fichiers FXML qui sont liés a ce controller
    @FXML
    private TextField topicOrSubjectTextField;
    @FXML
    private TableView<Project> projectTable;
    @FXML
    private TableColumn<Project, Long> idColumn;
    @FXML
    private TableColumn<Project, String> subjectColumn;
    @FXML
    private TableColumn<Project, String> topicColumn;
    @FXML
    private TableColumn<Project, LocalDate> deadlineColumn;
    @FXML
    private TableColumn<Project, Void> projectButton;
    public void setMain(JavaFXApplication main){
        this.main=main;
    }

    //Ces fonctions sont activé quand les boutons de l'interface graphique sont activés
    @FXML
    public void getDisplayProjects() {
        List<Project> projects = projectService.getProjects();
        try{
            main.showMainView();
        }catch(Exception e){
            e.printStackTrace();
        }
    }

    @FXML
    private void getCreateProject() {
        main.showProjectForm();
    }


    @FXML //Permet de filtrer et d'afficher uniquement certains projets
    private void getDisplayProjectsByString(){
        String subjectOrTopic=topicOrSubjectTextField.getText();
        List<Project> projects=projectService.getProjectBySubject(subjectOrTopic);
        if(projects.isEmpty()){
            Project project=projectService.getProjectByTopic(subjectOrTopic);
            if(project!=null){
                projects.add(project);
            }
        }
        if(projects.isEmpty()){
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Wrong request");
            alert.setHeaderText(null);
            alert.setContentText("Aucun projet ne correspond");
            alert.showAndWait();
            getDisplayProjects();
        }
        else{
            main.displayProjects(projects);
        }
        topicOrSubjectTextField.setText(null);
    }

    //Configure la table qui permet d'afficher la liste des projets
    public void configureTable(List<Project> projects) {
        idColumn.setCellValueFactory(new PropertyValueFactory<>("id"));
        subjectColumn.setCellValueFactory(new PropertyValueFactory<>("subject"));
        topicColumn.setCellValueFactory(new PropertyValueFactory<>("topic"));
        deadlineColumn.setCellValueFactory(new PropertyValueFactory<>("finalDate"));
        projectTable.setItems(FXCollections.observableArrayList(projects));
        styleTableColumn(idColumn);
        styleTableColumn(subjectColumn);
        styleTableColumn(topicColumn);
        styleTableColumn(deadlineColumn);
        projectButton.setCellFactory(param->new TableCell<Project,Void>(){ //Configure la colonne des boutons
            private final Button projectPage=new Button("Project Interface");

            {
                projectPage.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white;");
            }

            @Override
            protected void updateItem(Void item,boolean empty){
                super.updateItem(item,empty);
                //Ne pas afficher le bouton si pas de project existant sur la ligne
                if(empty){
                    setGraphic(null);
                }
                else{
                    Project currentProject=getTableView().getItems().get(getIndex());
                    projectPage.setOnAction(event->main.openProjectWindow(currentProject)); //Lorsque le bouton est cliqué, la page d'interface du projet sera ouverte
                    setGraphic(projectPage);//Affichage du bouton
                }
            }
        });
    }

    private <T> void styleTableColumn(TableColumn<Project, T> column) {
        column.setCellFactory(tc -> new TableCell<Project, T>() {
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


    public List<Project> initializeProjects() {
        return projectService.getProjects();
    }

    public void addProjectToTable(Project project) {
        projectTable.getItems().add(project);
    }
}