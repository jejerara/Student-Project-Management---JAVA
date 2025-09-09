package Projet_Java.Application;
import Projet_Java.Application.Controller.*;
import Projet_Java.Application.Model.Pair;
import Projet_Java.Application.Model.Project;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.context.ConfigurableApplicationContext;

import java.io.IOException;
import java.util.List;

public class JavaFXApplication extends Application{
    private ConfigurableApplicationContext applicationContext;
    private Stage primaryStage;
    private static BorderPane mainLayout;

    @Override
    public void init() throws Exception {
        String[] args = getParameters().getRaw().toArray(new String[0]);

        //Démarre l'application Spring Boot
        this.applicationContext = new SpringApplicationBuilder()
                .sources(MySpringApplication.class)
                .run(args);
    }
    //Charge l'interface JavaFX
    @Override
    public void start(Stage primaryStage) throws Exception {
        this.primaryStage=primaryStage;
        this.primaryStage.setTitle("Student Management Project");
        this.primaryStage.setWidth(700);
        this.primaryStage.setHeight(450);
        showMainView();
    }

    //Interface principale pour visualiser tous les projets
    public void showMainView() throws Exception{
        FXMLLoader loader=new FXMLLoader(JavaFXApplication.class.getResource("/view/DisplayProjects.fxml"));
        loader.setControllerFactory(applicationContext::getBean);
        mainLayout=loader.load();
        Scene scene=new Scene(mainLayout);
        primaryStage.setScene(scene);
        primaryStage.show();
        InterfaceController controller= loader.getController();
        controller.setMain(this);
        controller.configureTable(controller.initializeProjects());
    }

    //Interface qui permet de créer un projet
    public void showProjectForm() {
        FXMLLoader loader=new FXMLLoader(JavaFXApplication.class.getResource("/view/CreateProject.fxml"));
        loader.setControllerFactory(applicationContext::getBean);
        try {
            BorderPane form=loader.load();
            Scene secondaryScene = new Scene(form);
            //Crée un nouvel objet Stage pour la fenêtre secondaire
            Stage secondaryStage = new Stage();
            secondaryStage.setTitle("Create a new Project");
            secondaryStage.setScene(secondaryScene);

            //Affiche la fenêtre secondaire
            secondaryStage.setX(primaryStage.getX() + 50);
            secondaryStage.setY(primaryStage.getY() + 50);
            secondaryStage.show();

            CreateProjectController controller=loader.getController();
            controller.initialize(secondaryStage);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    //Interface qui permet de créer un binome
    public void showPairForm(Project currentProject){
        FXMLLoader loader = new FXMLLoader(JavaFXApplication.class.getResource("/view/CreatePair.fxml"));
        loader.setControllerFactory(applicationContext::getBean);
        try{
            BorderPane form = loader.load();
            Scene secondaryScene = new Scene(form);

            //Crée un nouvel objet Stage pour la fenêtre secondaire
            Stage secondaryStage = new Stage();
            secondaryStage.setTitle("Create a new Pair");
            secondaryStage.setScene(secondaryScene);

            //Affiche la fenêtre secondaire
            secondaryStage.setX(primaryStage.getX() + 50);
            secondaryStage.setY(primaryStage.getY() + 50);
            secondaryStage.show();

            CreatePairController controller=loader.getController();
            controller.initialize(currentProject,secondaryStage);
        }catch(IOException e){
            e.printStackTrace();
        }
    }
    //Remplit la table de projets avec la liste de projets projectList
    public void displayProjects(List<Project> projectList) {
        FXMLLoader loader=new FXMLLoader();
        loader.setLocation(JavaFXApplication.class.getResource("/view/DisplayProjects.fxml"));
        loader.setControllerFactory(applicationContext::getBean);
        try {
            BorderPane projects=loader.load();
            mainLayout.setTop(null);
            mainLayout.setCenter(projects);

            InterfaceController controller=loader.getController();
            controller.configureTable(projectList);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    //Interface qui permet de voir les informations d'un projet
    public void openProjectWindow(Project project){
        FXMLLoader loader=new FXMLLoader();
        loader.setLocation(JavaFXApplication.class.getResource("/view/DisplaySingleProject.fxml"));
        loader.setControllerFactory(applicationContext::getBean);
        try {
            BorderPane projectPage=loader.load();
            Scene newScene = new Scene(projectPage);
            Stage primaryStage = (Stage) mainLayout.getScene().getWindow();
            primaryStage.setScene(newScene);

            DisplayProjectController controller=loader.getController();
            controller.setMain(this);
            controller.initializeProject(project);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }


    //Interface qui permet de voir les informations d'un binome et de les modifier si necessaire
    public void openPairWindow(Pair currentPair) {
        FXMLLoader loader=new FXMLLoader();
        loader.setLocation(JavaFXApplication.class.getResource("/view/ModifyPair.fxml"));
        loader.setControllerFactory(applicationContext::getBean);
        try {
            BorderPane form = loader.load();
            Scene secondaryScene = new Scene(form);

            //Crée un nouvel objet Stage pour la fenêtre secondaire
            Stage secondaryStage = new Stage();
            secondaryStage.setTitle("Create a new Pair");
            secondaryStage.setScene(secondaryScene);

            //Affiche la fenêtre secondaire
            secondaryStage.setX(primaryStage.getX() + 50);
            secondaryStage.setY(primaryStage.getY() + 50);
            secondaryStage.show();
            ModifyPairController controller=loader.getController();
            controller.configure(currentPair,secondaryStage);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    //Permet d'arreter l'application Spring lorsque l'interface graphique est fermée par l'utilisateur
    @Override
    public void stop() throws Exception {
        applicationContext.close();
        Platform.exit();
    }

}
